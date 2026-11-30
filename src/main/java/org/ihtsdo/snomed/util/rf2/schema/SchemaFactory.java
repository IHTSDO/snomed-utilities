package org.ihtsdo.snomed.util.rf2.schema;

import java.util.List;
import java.util.regex.Pattern;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SchemaFactory {

	public static final String OWL = "OWL";
	public static final String REL_2 = "rel2";
	public static final String DER_2 = "der2";
	public static final String SCT_2 = "sct2";
	public static final String FILE_NAME_SEPARATOR = "_";
	public static final String COLUMN_SEPARATOR = "\t";

	public static final int SIMPLE_REFSET_FIELD_COUNT = 6;
	public static final char REFSET_FILENAME_CONCEPT_FIELD = 'c';
	public static final char REFSET_FILENAME_INTEGER_FIELD = 'i';
	public static final char REFSET_FILENAME_STRING_FIELD = 's';

	private static final String NO_MATCH_PREFIX = "Input file not RF2, ";
	private static final Logger LOGGER = LoggerFactory.getLogger(SchemaFactory.class);

	// Release package type tag that the current file naming convention adds directly after the content type,
	// e.g. sct2_ConceptEdition_Full_INT_20270701.txt and der2_RefsetEdition_SimpleFull_INT_20261001.txt
	private static final List<String> PACKAGE_TYPE_TAGS = List.of("Edition", "Extension", "Derivative");

	private static final Pattern OWL_REFSET_PATTERN = Pattern.compile("^.*(OWLExpression|OWLAxiom|OWLOntology)+(Delta|Snapshot|Full)$");

	public TableSchema createSchemaBean(String filename) throws FileRecognitionException {
		TableSchema schema = null;

		// General File Naming Pattern
		// <FileType>_<ContentType>_<ContentSubType>_<Country|Namespace>_<VersionDate>.<Extension>
		// See http://www.snomed.org/tig?t=fng2_convention


		if (filename.endsWith(".txt")) {

			String filenameNoExtension = filename.substring(0, filename.indexOf("."));
			String[] nameParts = filenameNoExtension.split(FILE_NAME_SEPARATOR);

			if (nameParts.length == 5) {
				// Ignore leading "x" (for a beta release) if present
				String fileType = nameParts[0].startsWith("x") ? nameParts[0].substring(1) : nameParts[0];
				// The table name keeps the tag; only the content type used to choose the schema drops it
				String contentTypeString = withoutPackageTypeTag(nameParts[1]);
				ComponentType componentType = ComponentType.lookup(contentTypeString);

				boolean relFile = fileType.equals(REL_2);
				boolean effectiveTimeMandatory = !relFile;
				boolean isOwlRefset = isOwlRefsetFile(contentTypeString, nameParts[2]);
				DataType sctidType;
				if (relFile) {
					sctidType = DataType.SCTID_OR_UUID;
					//OWl refset
					//INFRA-2448
					if (isOwlRefset) {
						fileType = SCT_2;
					} else if (componentType == ComponentType.REFSET) {
						fileType = DER_2;
					} else {
						// Core component
						fileType = SCT_2;
					}
					filenameNoExtension = filenameNoExtension.replace(REL_2, fileType);
				} else {
					sctidType = DataType.SCTID;
				}

				if (fileType.equals(DER_2) || isOwlRefset) {
					if (contentTypeString.equals(ComponentType.REFSET.toString())) {
						// Simple Refset
						schema = createSimpleRefsetSchema(filenameNoExtension, relFile, sctidType);
					} else if (contentTypeString.endsWith(ComponentType.REFSET.toString())) {
						// Other Refset

						// Start with Simple Refset
						schema = createSimpleRefsetSchema(filenameNoExtension, relFile, sctidType);

						// Use the contentType prefix characters for datatypes of additional fields without field names at this point.
						char[] additionalFieldTypes = contentTypeString.replace(ComponentType.REFSET.toString(), "").toCharArray();

						for (char additionalFieldType : additionalFieldTypes) {
							DataType type = switch (additionalFieldType) {
                                case REFSET_FILENAME_CONCEPT_FIELD -> sctidType;
                                case REFSET_FILENAME_INTEGER_FIELD -> DataType.INTEGER;
                                case REFSET_FILENAME_STRING_FIELD -> DataType.STRING;
                                default ->
                                        throw new FileRecognitionException("Unexpected character '" + additionalFieldType + "' within content " +
                                                "type section of Refset filename.");
                            };
                            schema.field(null, type);
						}
					} else {
						LOGGER.info(NO_MATCH_PREFIX + "file type {} with Content type {} is not supported.", fileType, contentTypeString);
					}
				} else if (fileType.equals(SCT_2)) {
					if (componentType == ComponentType.CONCEPT) {
						schema = new TableSchema(componentType, filenameNoExtension)
								.field("id", sctidType)
								.field("effectiveTime", DataType.TIME, effectiveTimeMandatory)
								.field("active", DataType.BOOLEAN)
								.field("moduleId", sctidType)
								.field("definitionStatusId", sctidType);

					} else if (componentType == ComponentType.DESCRIPTION || componentType == ComponentType.TEXT_DEFINITION) {
						schema = new TableSchema(componentType, filenameNoExtension)
								.field("id", sctidType)
								.field("effectiveTime", DataType.TIME, effectiveTimeMandatory)
								.field("active", DataType.BOOLEAN)
								.field("moduleId", sctidType)
								.field("conceptId", sctidType)
								.field("languageCode", DataType.STRING)
								.field("typeId", sctidType)
								.field("term", DataType.STRING)
								.field("caseSignificanceId", sctidType);

					} else if (componentType == ComponentType.STATED_RELATIONSHIP || componentType == ComponentType.RELATIONSHIP
							|| componentType == ComponentType.RELATIONSHIP_CONCRETE_VALUES) {
						schema = new TableSchema(componentType, filenameNoExtension)
								.field("id", sctidType)
								.field("effectiveTime", DataType.TIME, effectiveTimeMandatory)
								.field("active", DataType.BOOLEAN)
								.field("moduleId", sctidType)
								.field("sourceId", sctidType);
						if (componentType == ComponentType.RELATIONSHIP_CONCRETE_VALUES) {
							schema.field("value", DataType.STRING);
						} else {
							schema.field("destinationId", sctidType);
						}
						schema.field("relationshipGroup", DataType.INTEGER)
								.field("typeId", sctidType)
								.field("characteristicTypeId", sctidType)
								.field("modifierId", sctidType);

					} else if (componentType == ComponentType.IDENTIFIER) {
						schema = new TableSchema(componentType, filenameNoExtension)
								.field("alternateIdentifier", DataType.STRING)
								.field("effectiveTime", DataType.TIME, effectiveTimeMandatory)
								.field("active", DataType.BOOLEAN)
								.field("moduleId", sctidType)
								.field("identifierSchemeId", sctidType)
								.field("referencedComponentId", sctidType);

					} else {
						LOGGER.info(NO_MATCH_PREFIX + "file type {} with Content type {} is not supported.", fileType, contentTypeString);
					}
				} else {
					LOGGER.info(NO_MATCH_PREFIX + "file type {} is not supported.", fileType);
				}
			} else {
				LOGGER.info(NO_MATCH_PREFIX + "unexpected filename format. Filename contains {} underscores, expected 4. Filename: {}", (nameParts.length - 1), filename);
			}
		} else {
			LOGGER.info(NO_MATCH_PREFIX + "incorrect file extension: {}", filename);
		}
		return schema;
	}

	/**
	 * @return the content type without a trailing release package type tag, e.g. {@code cRefset} for {@code cRefsetEdition}
	 * and {@code Concept} for {@code ConceptExtension}; unchanged when there is no tag
	 */
	static String withoutPackageTypeTag(String contentType) {
		for (String tag : PACKAGE_TYPE_TAGS) {
			if (contentType.length() > tag.length() && contentType.endsWith(tag)) {
				return contentType.substring(0, contentType.length() - tag.length());
			}
		}
		return contentType;
	}

	private boolean isOwlRefsetFile(String contentType, String contentSubType) {
		return contentType.equals("sRefset") && (contentSubType.startsWith(OWL) || OWL_REFSET_PATTERN.matcher(contentSubType).matches());
	}

	public void populateExtendedRefsetAdditionalFieldNames(TableSchema schema, String headerLine) {
		String[] fieldNames = headerLine.split(COLUMN_SEPARATOR);
		List<Field> fields = schema.getFields();
		for (int i = 0; i < fields.size(); i++) {
			Field field = fields.get(i);
			if (field.getName() == null) {
				field.setName(fieldNames[i]);
			}
		}
	}

	private TableSchema createSimpleRefsetSchema(String filenameNoExtension, boolean relFile, DataType sctidType) {
		return new TableSchema(ComponentType.REFSET, filenameNoExtension)
								.field("id", DataType.UUID, !relFile)
								.field("effectiveTime", DataType.TIME, !relFile)
								.field("active", DataType.BOOLEAN)
								.field("moduleId", sctidType)
								.field("refsetId", sctidType)
								.field("referencedComponentId", sctidType);
	}

}
