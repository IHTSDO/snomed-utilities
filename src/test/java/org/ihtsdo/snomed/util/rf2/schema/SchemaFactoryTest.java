package org.ihtsdo.snomed.util.rf2.schema;

import java.util.List;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class SchemaFactoryTest {

	private SchemaFactory schemaFactory;

	@Before
	public void setUp() {
		schemaFactory = new SchemaFactory();
	}
	
	@Test
	public void testCreateSchemaBeanForOWLOntologyRefset() throws Exception {
		String filename = "rel2_sRefset_OWLOntologyDelta_INT_20180731.txt";
		String headerLine = "id\teffectiveTime\tactive\tmoduleId\trefsetId\treferencedComponentId\towlExpression";
		TableSchema schemaBean = schemaFactory.createSchemaBean(filename);
		schemaFactory.populateExtendedRefsetAdditionalFieldNames(schemaBean, headerLine);

		assertEquals(ComponentType.REFSET, schemaBean.getComponentType());
		assertEquals("sct2_sRefset_OWLOntologyDelta_INT_20180731", schemaBean.getTableName());
		List<Field> fields = schemaBean.getFields();
		assertEquals(7, fields.size());
		assertRelOwlRefsetFields(fields);
	}
	
	@Test
	public void testCreateSchemaBeanForOwlAxiomRefset() throws Exception {
		String filename = "rel2_sRefset_OWLAxiomDelta_INT_20180731.txt";
		String headerLine = "id\teffectiveTime\tactive\tmoduleId\trefsetId\treferencedComponentId\towlExpression";
		TableSchema schemaBean = schemaFactory.createSchemaBean(filename);
		schemaFactory.populateExtendedRefsetAdditionalFieldNames(schemaBean, headerLine);

		assertEquals(ComponentType.REFSET, schemaBean.getComponentType());
		assertEquals("sct2_sRefset_OWLAxiomDelta_INT_20180731", schemaBean.getTableName());
		List<Field> fields = schemaBean.getFields();
		assertEquals(7, fields.size());
		assertRelOwlRefsetFields(fields);
	}

	@Test
	public void testCreateSchemaBeanForOWLExpressionRefset() throws Exception {
		String filename = "rel2_sRefset_OWLExpressionDelta_INT_20180731.txt";
		String headerLine = "id\teffectiveTime\tactive\tmoduleId\trefsetId\treferencedComponentId\towlExpression";
		TableSchema schemaBean = schemaFactory.createSchemaBean(filename);
		schemaFactory.populateExtendedRefsetAdditionalFieldNames(schemaBean, headerLine);

		assertEquals(ComponentType.REFSET, schemaBean.getComponentType());
		assertEquals("sct2_sRefset_OWLExpressionDelta_INT_20180731", schemaBean.getTableName());
		List<Field> fields = schemaBean.getFields();
		assertEquals(7, fields.size());
		assertRelOwlRefsetFields(fields);
	}

	@Test
	public void testCreateSchemaBeanForOWLExpressionRefsetWithAdditionalName() throws Exception {
		String filename1 = "rel2_sRefset_MedDRAOWLExpressionDelta_INT_20180731.txt";
		String headerLine = "id\teffectiveTime\tactive\tmoduleId\trefsetId\treferencedComponentId\towlExpression";
		TableSchema schemaBean = schemaFactory.createSchemaBean(filename1);
		schemaFactory.populateExtendedRefsetAdditionalFieldNames(schemaBean, headerLine);

		assertEquals(ComponentType.REFSET, schemaBean.getComponentType());
		assertEquals("sct2_sRefset_MedDRAOWLExpressionDelta_INT_20180731", schemaBean.getTableName());
		List<Field> fields = schemaBean.getFields();
		assertEquals(7, fields.size());
		assertRelOwlRefsetFields(fields);

		String filename2 = "rel2_sRefset_OWLExpressionSpanishExtensionDelta_INT_20180731.txt";
		schemaBean = schemaFactory.createSchemaBean(filename2);
		schemaFactory.populateExtendedRefsetAdditionalFieldNames(schemaBean, headerLine);
		assertEquals("sct2_sRefset_OWLExpressionSpanishExtensionDelta_INT_20180731", schemaBean.getTableName());
	}

	@Test
	public void testCreateSchemaBeanRelSimpleRefset() throws Exception {
		String filename = "rel2_Refset_SimpleDelta_INT_20140831.txt";
		String headerLine = "id\teffectiveTime\tactive\tmoduleId\trefsetId\treferencedComponentId";

		TableSchema schemaBean = schemaFactory.createSchemaBean(filename);
		schemaFactory.populateExtendedRefsetAdditionalFieldNames(schemaBean, headerLine);

		assertEquals(ComponentType.REFSET, schemaBean.getComponentType());
		assertEquals("der2_Refset_SimpleDelta_INT_20140831", schemaBean.getTableName());
		List<Field> fields = schemaBean.getFields();
		assertEquals(6, fields.size());
		assertFirstSixRelSimpleRefsetFields(fields);
	}

	@Test
	public void testCreateSchemaBeanRelSimpleBetaRefset() throws Exception {
		String filename = "xrel2_Refset_SimpleDelta_INT_20140831.txt";
		String headerLine = "id\teffectiveTime\tactive\tmoduleId\trefsetId\treferencedComponentId";

		TableSchema schemaBean = schemaFactory.createSchemaBean(filename);
		schemaFactory.populateExtendedRefsetAdditionalFieldNames(schemaBean, headerLine);

		assertEquals(ComponentType.REFSET, schemaBean.getComponentType());
		assertEquals("der2_Refset_SimpleDelta_INT_20140831", schemaBean.getTableName());
		List<Field> fields = schemaBean.getFields();
		assertEquals(6, fields.size());
		assertFirstSixRelSimpleRefsetFields(fields);
	}

	@Test
	public void testCreateSchemaBeanDerSimpleRefset() throws Exception {
		String filename = "der2_Refset_SimpleDelta_INT_20140831.txt";
		String headerLine = "id\teffectiveTime\tactive\tmoduleId\trefsetId\treferencedComponentId";

		TableSchema schemaBean = schemaFactory.createSchemaBean(filename);
		schemaFactory.populateExtendedRefsetAdditionalFieldNames(schemaBean, headerLine);

		assertEquals(ComponentType.REFSET, schemaBean.getComponentType());
		assertEquals("der2_Refset_SimpleDelta_INT_20140831", schemaBean.getTableName());
		List<Field> fields = schemaBean.getFields();
		assertEquals(6, fields.size());
		assertFirstSixDerSimpleRefsetFields(fields);
	}

	@Test
	public void testCreateSchemaBeanRelAttributeValueRefset() throws Exception {
		String filename = "rel2_cRefset_AttributeValueDelta_INT_20140831.txt";
		String headerLine = "id\teffectiveTime\tactive\tmoduleId\trefsetId\treferencedComponentId\tvalueId";

		TableSchema schemaBean = schemaFactory.createSchemaBean(filename);
		schemaFactory.populateExtendedRefsetAdditionalFieldNames(schemaBean, headerLine);

		assertEquals(ComponentType.REFSET, schemaBean.getComponentType());
		assertEquals("der2_cRefset_AttributeValueDelta_INT_20140831", schemaBean.getTableName());
		List<Field> fields = schemaBean.getFields();
		assertEquals(7, fields.size());
		assertFirstSixRelSimpleRefsetFields(fields);

		// Assert additional fields
		assertEquals("valueId", fields.get(6).getName());
		assertEquals(DataType.SCTID_OR_UUID, fields.get(6).getType());
		assertTrue(fields.get(6).isMandatory());
	}

	@Test
	public void testCreateSchemaBeanDerAttributeValueRefset() throws Exception {
		String filename = "der2_cRefset_AttributeValueDelta_INT_20140831.txt";
		String headerLine = "id\teffectiveTime\tactive\tmoduleId\trefsetId\treferencedComponentId\tvalueId";

		TableSchema schemaBean = schemaFactory.createSchemaBean(filename);
		schemaFactory.populateExtendedRefsetAdditionalFieldNames(schemaBean, headerLine);

		assertEquals(ComponentType.REFSET, schemaBean.getComponentType());
		assertEquals("der2_cRefset_AttributeValueDelta_INT_20140831", schemaBean.getTableName());
		List<Field> fields = schemaBean.getFields();
		assertEquals(7, fields.size());
		assertFirstSixDerSimpleRefsetFields(fields);

		// Assert additional fields
		assertEquals("valueId", fields.get(6).getName());
		assertEquals(DataType.SCTID, fields.get(6).getType());
		assertTrue(fields.get(6).isMandatory());
	}

	@Test
	public void testCreateSchemaBeanRelExtendedMapRefset() throws Exception {
		String filename = "rel2_iisssccRefset_ExtendedMapDelta_INT_20140131.txt";
		// First time standard release
		testCreateSchemaBeanRelExtendedMapRefsetImpl(filename);

		// Again as a beta release
		testCreateSchemaBeanRelExtendedMapRefsetImpl("x" + filename);

	}

	private void testCreateSchemaBeanRelExtendedMapRefsetImpl(String filename) throws Exception {
		String headerLine = "id\teffectiveTime\tactive\tmoduleId\trefsetId\treferencedComponentId\t" +
				"mapGroup\tmapPriority\tmapRule\tmapAdvice\tmapTarget\tcorrelationId\tmapCategoryId";

		TableSchema schemaBean = schemaFactory.createSchemaBean(filename);
		schemaFactory.populateExtendedRefsetAdditionalFieldNames(schemaBean, headerLine);

		assertEquals(ComponentType.REFSET, schemaBean.getComponentType());
		assertEquals("der2_iisssccRefset_ExtendedMapDelta_INT_20140131", schemaBean.getTableName());
		List<Field> fields = schemaBean.getFields();
		assertEquals(13, fields.size());
		assertFirstSixRelSimpleRefsetFields(fields);

		// Assert additional fields
		assertEquals("mapGroup", fields.get(6).getName());
		assertEquals(DataType.INTEGER, fields.get(6).getType());
		assertTrue(fields.get(6).isMandatory());

		assertEquals("mapPriority", fields.get(7).getName());
		assertEquals(DataType.INTEGER, fields.get(7).getType());
		assertTrue(fields.get(7).isMandatory());

		assertEquals("mapRule", fields.get(8).getName());
		assertEquals(DataType.STRING, fields.get(8).getType());
		assertTrue(fields.get(8).isMandatory());

		assertEquals("mapAdvice", fields.get(9).getName());
		assertEquals(DataType.STRING, fields.get(9).getType());
		assertTrue(fields.get(9).isMandatory());

		assertEquals("mapTarget", fields.get(10).getName());
		assertEquals(DataType.STRING, fields.get(10).getType());
		assertTrue(fields.get(10).isMandatory());

		assertEquals("correlationId", fields.get(11).getName());
		assertEquals(DataType.SCTID_OR_UUID, fields.get(11).getType());
		assertTrue(fields.get(11).isMandatory());

		assertEquals("mapCategoryId", fields.get(12).getName());
		assertEquals(DataType.SCTID_OR_UUID, fields.get(12).getType());
		assertTrue(fields.get(12).isMandatory());
	}

	@Test
	public void testCreateSchemaBeanDerExtendedMapRefset() throws Exception {
		String filename = "der2_iisssccRefset_ExtendedMapDelta_INT_20140131.txt";
		String headerLine = "id\teffectiveTime\tactive\tmoduleId\trefsetId\treferencedComponentId\t" +
				"mapGroup\tmapPriority\tmapRule\tmapAdvice\tmapTarget\tcorrelationId\tmapCategoryId";

		TableSchema schemaBean = schemaFactory.createSchemaBean(filename);
		schemaFactory.populateExtendedRefsetAdditionalFieldNames(schemaBean, headerLine);

		assertEquals(ComponentType.REFSET, schemaBean.getComponentType());
		assertEquals("der2_iisssccRefset_ExtendedMapDelta_INT_20140131", schemaBean.getTableName());
		List<Field> fields = schemaBean.getFields();
		assertEquals(13, fields.size());
		assertFirstSixDerSimpleRefsetFields(fields);

		// Assert additional fields
		assertEquals("mapGroup", fields.get(6).getName());
		assertEquals(DataType.INTEGER, fields.get(6).getType());
		assertTrue(fields.get(6).isMandatory());

		assertEquals("mapPriority", fields.get(7).getName());
		assertEquals(DataType.INTEGER, fields.get(7).getType());
		assertTrue(fields.get(7).isMandatory());

		assertEquals("mapRule", fields.get(8).getName());
		assertEquals(DataType.STRING, fields.get(8).getType());
		assertTrue(fields.get(8).isMandatory());

		assertEquals("mapAdvice", fields.get(9).getName());
		assertEquals(DataType.STRING, fields.get(9).getType());
		assertTrue(fields.get(9).isMandatory());

		assertEquals("mapTarget", fields.get(10).getName());
		assertEquals(DataType.STRING, fields.get(10).getType());
		assertTrue(fields.get(10).isMandatory());

		assertEquals("correlationId", fields.get(11).getName());
		assertEquals(DataType.SCTID, fields.get(11).getType());
		assertTrue(fields.get(11).isMandatory());

		assertEquals("mapCategoryId", fields.get(12).getName());
		assertEquals(DataType.SCTID, fields.get(12).getType());
		assertTrue(fields.get(12).isMandatory());
	}

	@Test
	public void testCreateSchemaBeanRelConcept() throws Exception {
		String filename = "rel2_Concept_Delta_INT_20140131.txt";

		TableSchema schemaBean = schemaFactory.createSchemaBean(filename);

		assertEquals(ComponentType.CONCEPT, schemaBean.getComponentType());
		assertEquals("sct2_Concept_Delta_INT_20140131", schemaBean.getTableName());
		List<Field> fields = schemaBean.getFields();
		assertEquals(5, fields.size());

		assertEquals("id", fields.get(0).getName());
		assertEquals(DataType.SCTID_OR_UUID, fields.get(0).getType());
		assertTrue(fields.get(0).isMandatory());

		assertEquals("effectiveTime", fields.get(1).getName());
		assertEquals(DataType.TIME, fields.get(1).getType());
		assertFalse(fields.get(1).isMandatory());

		assertEquals("active", fields.get(2).getName());
		assertEquals(DataType.BOOLEAN, fields.get(2).getType());
		assertTrue(fields.get(2).isMandatory());

		assertEquals("moduleId", fields.get(3).getName());
		assertEquals(DataType.SCTID_OR_UUID, fields.get(3).getType());
		assertTrue(fields.get(3).isMandatory());

		assertEquals("definitionStatusId", fields.get(4).getName());
		assertEquals(DataType.SCTID_OR_UUID, fields.get(4).getType());
		assertTrue(fields.get(4).isMandatory());
	}

	@Test
	public void testCreateSchemaBeanSctConcept() throws Exception {
		String filename = "sct2_Concept_Delta_INT_20140131.txt";

		TableSchema schemaBean = schemaFactory.createSchemaBean(filename);

		assertEquals(ComponentType.CONCEPT, schemaBean.getComponentType());
		assertEquals("sct2_Concept_Delta_INT_20140131", schemaBean.getTableName());
		List<Field> fields = schemaBean.getFields();
		assertEquals(5, fields.size());

		assertEquals("id", fields.get(0).getName());
		assertEquals(DataType.SCTID, fields.get(0).getType());
		assertTrue(fields.get(0).isMandatory());

		assertEquals("effectiveTime", fields.get(1).getName());
		assertEquals(DataType.TIME, fields.get(1).getType());
		assertTrue(fields.get(1).isMandatory());

		assertEquals("active", fields.get(2).getName());
		assertEquals(DataType.BOOLEAN, fields.get(2).getType());
		assertTrue(fields.get(2).isMandatory());

		assertEquals("moduleId", fields.get(3).getName());
		assertEquals(DataType.SCTID, fields.get(3).getType());
		assertTrue(fields.get(3).isMandatory());

		assertEquals("definitionStatusId", fields.get(4).getName());
		assertEquals(DataType.SCTID, fields.get(4).getType());
		assertTrue(fields.get(4).isMandatory());
	}

	@Test
	public void testCreateSchemaBeanSctDescriptionPre() throws Exception {
		String filename = "rel2_Description_Delta-en_INT_20140731.txt";

		TableSchema schemaBean = schemaFactory.createSchemaBean(filename);

		Assert.assertNotNull("tableSchema should not be null", schemaBean);

		assertEquals(ComponentType.DESCRIPTION, schemaBean.getComponentType());
		assertEquals("sct2_Description_Deltaen_INT_20140731", schemaBean.getTableName());
		List<Field> fields = schemaBean.getFields();
		assertEquals(9, fields.size());

		assertEquals("id", fields.get(0).getName());
		assertEquals(DataType.SCTID_OR_UUID, fields.get(0).getType());
		assertTrue(fields.get(0).isMandatory());

		assertEquals("effectiveTime", fields.get(1).getName());
		assertEquals(DataType.TIME, fields.get(1).getType());
		assertFalse(fields.get(1).isMandatory());

		assertEquals("active", fields.get(2).getName());
		assertEquals(DataType.BOOLEAN, fields.get(2).getType());
		assertTrue(fields.get(2).isMandatory());

		assertEquals("moduleId", fields.get(3).getName());
		assertEquals(DataType.SCTID_OR_UUID, fields.get(3).getType());
		assertTrue(fields.get(3).isMandatory());

		assertEquals("conceptId", fields.get(4).getName());
		assertEquals(DataType.SCTID_OR_UUID, fields.get(4).getType());
		assertTrue(fields.get(4).isMandatory());

		assertEquals("languageCode", fields.get(5).getName());
		assertEquals(DataType.STRING, fields.get(5).getType());
		assertTrue(fields.get(5).isMandatory());

		assertEquals("typeId", fields.get(6).getName());
		assertEquals(DataType.SCTID_OR_UUID, fields.get(6).getType());
		assertTrue(fields.get(6).isMandatory());

		assertEquals("term", fields.get(7).getName());
		assertEquals(DataType.STRING, fields.get(7).getType());
		assertTrue(fields.get(7).isMandatory());

		assertEquals("caseSignificanceId", fields.get(8).getName());
		assertEquals(DataType.SCTID_OR_UUID, fields.get(8).getType());
		assertTrue(fields.get(8).isMandatory());
	}

	@Test
	public void testCreateSchemaBeanSctDescriptionPost() throws Exception {
		String filename = "sct2_Description_Delta-en_INT_20140731.txt";

		TableSchema schemaBean = schemaFactory.createSchemaBean(filename);

		Assert.assertNotNull("tableSchema should not be null", schemaBean);

		assertEquals(ComponentType.DESCRIPTION, schemaBean.getComponentType());
		assertEquals("sct2_Description_Deltaen_INT_20140731", schemaBean.getTableName());
		List<Field> fields = schemaBean.getFields();
		assertEquals(9, fields.size());

		assertEquals("id", fields.get(0).getName());
		assertEquals(DataType.SCTID, fields.get(0).getType());
		assertTrue(fields.get(0).isMandatory());

		assertEquals("effectiveTime", fields.get(1).getName());
		assertEquals(DataType.TIME, fields.get(1).getType());
		assertTrue(fields.get(1).isMandatory());
		assertTrue(fields.get(1).isMandatory());

		assertEquals("active", fields.get(2).getName());
		assertEquals(DataType.BOOLEAN, fields.get(2).getType());
		assertTrue(fields.get(2).isMandatory());

		assertEquals("moduleId", fields.get(3).getName());
		assertEquals(DataType.SCTID, fields.get(3).getType());
		assertTrue(fields.get(3).isMandatory());

		assertEquals("conceptId", fields.get(4).getName());
		assertEquals(DataType.SCTID, fields.get(4).getType());
		assertTrue(fields.get(4).isMandatory());

		assertEquals("languageCode", fields.get(5).getName());
		assertEquals(DataType.STRING, fields.get(5).getType());
		assertTrue(fields.get(5).isMandatory());

		assertEquals("typeId", fields.get(6).getName());
		assertEquals(DataType.SCTID, fields.get(6).getType());
		assertTrue(fields.get(6).isMandatory());

		assertEquals("term", fields.get(7).getName());
		assertEquals(DataType.STRING, fields.get(7).getType());
		assertTrue(fields.get(7).isMandatory());

		assertEquals("caseSignificanceId", fields.get(8).getName());
		assertEquals(DataType.SCTID, fields.get(8).getType());
		assertTrue(fields.get(8).isMandatory());
	}

	@Test
	public void testCreateSchemaBeanSctTextDefinitionPre() throws Exception {
		String filename = "rel2_TextDefinition_Delta-en_INT_20140731.txt";

		TableSchema schemaBean = schemaFactory.createSchemaBean(filename);

		Assert.assertNotNull("tableSchema should not be null", schemaBean);

		assertEquals(ComponentType.TEXT_DEFINITION, schemaBean.getComponentType());
		assertEquals("sct2_TextDefinition_Deltaen_INT_20140731", schemaBean.getTableName());
		List<Field> fields = schemaBean.getFields();
		assertEquals(9, fields.size());

		assertEquals("id", fields.get(0).getName());
		assertEquals(DataType.SCTID_OR_UUID, fields.get(0).getType());
		assertTrue(fields.get(0).isMandatory());

		assertEquals("effectiveTime", fields.get(1).getName());
		assertEquals(DataType.TIME, fields.get(1).getType());
		assertFalse(fields.get(1).isMandatory());

		assertEquals("active", fields.get(2).getName());
		assertEquals(DataType.BOOLEAN, fields.get(2).getType());
		assertTrue(fields.get(2).isMandatory());

		assertEquals("moduleId", fields.get(3).getName());
		assertEquals(DataType.SCTID_OR_UUID, fields.get(3).getType());
		assertTrue(fields.get(3).isMandatory());

		assertEquals("conceptId", fields.get(4).getName());
		assertEquals(DataType.SCTID_OR_UUID, fields.get(4).getType());
		assertTrue(fields.get(4).isMandatory());

		assertEquals("languageCode", fields.get(5).getName());
		assertEquals(DataType.STRING, fields.get(5).getType());
		assertTrue(fields.get(5).isMandatory());

		assertEquals("typeId", fields.get(6).getName());
		assertEquals(DataType.SCTID_OR_UUID, fields.get(6).getType());
		assertTrue(fields.get(6).isMandatory());

		assertEquals("term", fields.get(7).getName());
		assertEquals(DataType.STRING, fields.get(7).getType());
		assertTrue(fields.get(7).isMandatory());

		assertEquals("caseSignificanceId", fields.get(8).getName());
		assertEquals(DataType.SCTID_OR_UUID, fields.get(8).getType());
		assertTrue(fields.get(8).isMandatory());
	}

	@Test
	public void testCreateSchemaBeanSctTextDefinitionPost() throws Exception {
		String filename = "sct2_TextDefinition_Delta-en_INT_20140731.txt";

		TableSchema schemaBean = schemaFactory.createSchemaBean(filename);

		Assert.assertNotNull("tableSchema should not be null", schemaBean);

		assertEquals(ComponentType.TEXT_DEFINITION, schemaBean.getComponentType());
		assertEquals("sct2_TextDefinition_Deltaen_INT_20140731", schemaBean.getTableName());
		List<Field> fields = schemaBean.getFields();
		assertEquals(9, fields.size());

		assertEquals("id", fields.get(0).getName());
		assertEquals(DataType.SCTID, fields.get(0).getType());
		assertTrue(fields.get(0).isMandatory());

		assertEquals("effectiveTime", fields.get(1).getName());
		assertEquals(DataType.TIME, fields.get(1).getType());
		assertTrue(fields.get(1).isMandatory());
		assertTrue(fields.get(1).isMandatory());

		assertEquals("active", fields.get(2).getName());
		assertEquals(DataType.BOOLEAN, fields.get(2).getType());
		assertTrue(fields.get(2).isMandatory());

		assertEquals("moduleId", fields.get(3).getName());
		assertEquals(DataType.SCTID, fields.get(3).getType());
		assertTrue(fields.get(3).isMandatory());

		assertEquals("conceptId", fields.get(4).getName());
		assertEquals(DataType.SCTID, fields.get(4).getType());
		assertTrue(fields.get(4).isMandatory());

		assertEquals("languageCode", fields.get(5).getName());
		assertEquals(DataType.STRING, fields.get(5).getType());
		assertTrue(fields.get(5).isMandatory());

		assertEquals("typeId", fields.get(6).getName());
		assertEquals(DataType.SCTID, fields.get(6).getType());
		assertTrue(fields.get(6).isMandatory());

		assertEquals("term", fields.get(7).getName());
		assertEquals(DataType.STRING, fields.get(7).getType());
		assertTrue(fields.get(7).isMandatory());

		assertEquals("caseSignificanceId", fields.get(8).getName());
		assertEquals(DataType.SCTID, fields.get(8).getType());
		assertTrue(fields.get(8).isMandatory());
	}

	@Test
	public void testCreateRelationshipConcreteValuesBeanPost() throws Exception {
		String filename = "sct2_RelationshipConcreteValues_Delta_INT_20210131.txt";

		TableSchema schemaBean = schemaFactory.createSchemaBean(filename);

		Assert.assertNotNull("tableSchema should not be null", schemaBean);

		assertEquals(ComponentType.RELATIONSHIP_CONCRETE_VALUES, schemaBean.getComponentType());
		assertEquals("sct2_RelationshipConcreteValues_Delta_INT_20210131", schemaBean.getTableName());
		List<Field> fields = schemaBean.getFields();
		assertEquals(10, fields.size());

		assertEquals("value", fields.get(5).getName());
		assertEquals(DataType.STRING, fields.get(5).getType());
	}


	@Test
	public void testCreateRelationshipBeanPost() throws Exception {
		String filename = "sct2_Relationship_Delta_INT_20210131.txt";

		TableSchema schemaBean = schemaFactory.createSchemaBean(filename);

		Assert.assertNotNull("tableSchema should not be null", schemaBean);

		assertEquals(ComponentType.RELATIONSHIP, schemaBean.getComponentType());
		assertEquals("sct2_Relationship_Delta_INT_20210131", schemaBean.getTableName());
		List<Field> fields = schemaBean.getFields();
		assertEquals(10, fields.size());

		assertEquals("destinationId", fields.get(5).getName());
		assertEquals(DataType.SCTID, fields.get(5).getType());
	}

	@Test(expected = FileRecognitionException.class)
	public void testCreateSchemaBeanBadNameRefset() throws Exception {
		String filename = "rel2_aRefset_SimpleDelta_INT_20140831.txt";

		schemaFactory.createSchemaBean(filename);
	}
	
	
	private void assertRelOwlRefsetFields(List<Field> fields) {
		assertEquals("id", fields.get(0).getName());
		assertEquals(DataType.UUID, fields.get(0).getType());
		assertFalse(fields.get(0).isMandatory());

		assertEquals("effectiveTime", fields.get(1).getName());
		assertEquals(DataType.TIME, fields.get(1).getType());
		assertFalse(fields.get(1).isMandatory());

		assertEquals("active", fields.get(2).getName());
		assertEquals(DataType.BOOLEAN, fields.get(2).getType());
		assertTrue(fields.get(2).isMandatory());

		assertEquals("moduleId", fields.get(3).getName());
		assertEquals(DataType.SCTID_OR_UUID, fields.get(3).getType());
		assertTrue(fields.get(3).isMandatory());

		assertEquals("refsetId", fields.get(4).getName());
		assertEquals(DataType.SCTID_OR_UUID, fields.get(4).getType());
		assertTrue(fields.get(4).isMandatory());

		assertEquals("referencedComponentId", fields.get(5).getName());
		assertEquals(DataType.SCTID_OR_UUID, fields.get(5).getType());
		assertTrue(fields.get(5).isMandatory());
		
		assertEquals("owlExpression", fields.get(6).getName());
		assertEquals(DataType.STRING, fields.get(6).getType());
		assertTrue(fields.get(6).isMandatory());
	}
	

	private void assertFirstSixRelSimpleRefsetFields(List<Field> fields) {
		assertEquals("id", fields.get(0).getName());
		assertEquals(DataType.UUID, fields.get(0).getType());
		assertFalse(fields.get(0).isMandatory());

		assertEquals("effectiveTime", fields.get(1).getName());
		assertEquals(DataType.TIME, fields.get(1).getType());
		assertFalse(fields.get(1).isMandatory());

		assertEquals("active", fields.get(2).getName());
		assertEquals(DataType.BOOLEAN, fields.get(2).getType());
		assertTrue(fields.get(2).isMandatory());

		assertEquals("moduleId", fields.get(3).getName());
		assertEquals(DataType.SCTID_OR_UUID, fields.get(3).getType());
		assertTrue(fields.get(3).isMandatory());

		assertEquals("refsetId", fields.get(4).getName());
		assertEquals(DataType.SCTID_OR_UUID, fields.get(4).getType());
		assertTrue(fields.get(4).isMandatory());

		assertEquals("referencedComponentId", fields.get(5).getName());
		assertEquals(DataType.SCTID_OR_UUID, fields.get(5).getType());
		assertTrue(fields.get(5).isMandatory());
	}

	private void assertFirstSixDerSimpleRefsetFields(List<Field> fields) {
		assertEquals("id", fields.get(0).getName());
		assertEquals(DataType.UUID, fields.get(0).getType());
		assertTrue(fields.get(0).isMandatory());

		assertEquals("effectiveTime", fields.get(1).getName());
		assertEquals(DataType.TIME, fields.get(1).getType());
		assertTrue(fields.get(1).isMandatory());

		assertEquals("active", fields.get(2).getName());
		assertEquals(DataType.BOOLEAN, fields.get(2).getType());
		assertTrue(fields.get(2).isMandatory());

		assertEquals("moduleId", fields.get(3).getName());
		assertEquals(DataType.SCTID, fields.get(3).getType());
		assertTrue(fields.get(3).isMandatory());

		assertEquals("refsetId", fields.get(4).getName());
		assertEquals(DataType.SCTID, fields.get(4).getType());
		assertTrue(fields.get(4).isMandatory());

		assertEquals("referencedComponentId", fields.get(5).getName());
		assertEquals(DataType.SCTID, fields.get(5).getType());
		assertTrue(fields.get(5).isMandatory());
	}

	@Test
	public void testCreateSchemaBeanForRefsetsWithPackageTypeTag() throws Exception {
		TableSchema simple = schemaFactory.createSchemaBean("der2_RefsetEdition_SimpleFull_INT_20261001.txt");
		assertEquals(ComponentType.REFSET, simple.getComponentType());
		assertEquals("der2_RefsetEdition_SimpleFull_INT_20261001", simple.getTableName());
		assertEquals(6, simple.getFields().size());

		TableSchema individualSimple = schemaFactory.createSchemaBean("der2_RefsetExtension_163381000267102SimpleFull_KR1000267_20261215.txt");
		assertEquals(ComponentType.REFSET, individualSimple.getComponentType());
		assertEquals(6, individualSimple.getFields().size());

		TableSchema association = schemaFactory.createSchemaBean("der2_cRefsetEdition_AssociationSnapshot_INT_20270701.txt");
		assertEquals(ComponentType.REFSET, association.getComponentType());
		assertEquals(7, association.getFields().size());
		assertEquals(DataType.SCTID, association.getFields().get(6).getType());

		TableSchema mrcm = schemaFactory.createSchemaBean("xder2_cissccRefsetDerivative_MRCMAttributeDomainDelta_INT_20270701.txt");
		assertEquals(12, mrcm.getFields().size());
		assertEquals(DataType.INTEGER, mrcm.getFields().get(7).getType());
	}

	@Test
	public void testCreateSchemaBeanForRelFilesWithPackageTypeTag() throws Exception {
		TableSchema owl = schemaFactory.createSchemaBean("rel2_sRefsetEdition_OWLExpressionDelta_INT_20270701.txt");
		assertEquals(ComponentType.REFSET, owl.getComponentType());
		assertEquals("sct2_sRefsetEdition_OWLExpressionDelta_INT_20270701", owl.getTableName());

		TableSchema association = schemaFactory.createSchemaBean("rel2_cRefsetEdition_AssociationDelta_INT_20270701.txt");
		assertEquals("der2_cRefsetEdition_AssociationDelta_INT_20270701", association.getTableName());
		assertEquals(DataType.SCTID_OR_UUID, association.getFields().get(6).getType());
	}

	@Test
	public void testCreateSchemaBeanForCoreComponentsWithPackageTypeTag() throws Exception {
		TableSchema concept = schemaFactory.createSchemaBean("sct2_ConceptEdition_Full_INT_20270701.txt");
		assertEquals(ComponentType.CONCEPT, concept.getComponentType());
		assertEquals("sct2_ConceptEdition_Full_INT_20270701", concept.getTableName());
		assertEquals(5, concept.getFields().size());

		assertEquals(ComponentType.DESCRIPTION, schemaFactory.createSchemaBean("xsct2_DescriptionExtension_Delta-en_BE1000172_20270701.txt").getComponentType());
		assertEquals(ComponentType.RELATIONSHIP_CONCRETE_VALUES, schemaFactory.createSchemaBean("sct2_RelationshipConcreteValuesEdition_Full_INT_20270701.txt").getComponentType());
		assertEquals(ComponentType.IDENTIFIER, schemaFactory.createSchemaBean("sct2_IdentifierDerivative_Snapshot_INT_20270701.txt").getComponentType());
	}

	@Test
	public void testWithoutPackageTypeTag() {
		assertEquals("cRefset", SchemaFactory.withoutPackageTypeTag("cRefsetEdition"));
		assertEquals("Refset", SchemaFactory.withoutPackageTypeTag("RefsetDerivative"));
		assertEquals("Concept", SchemaFactory.withoutPackageTypeTag("ConceptExtension"));
		assertEquals("cRefset", SchemaFactory.withoutPackageTypeTag("cRefset"));
		assertEquals("Edition", SchemaFactory.withoutPackageTypeTag("Edition"));
	}

	@Test
	public void testUnknownPackageTypeTagIsNotRecognised() throws Exception {
		assertNull(schemaFactory.createSchemaBean("sct2_ConceptRelease_Full_INT_20270701.txt"));
		assertNull(schemaFactory.createSchemaBean("der2_cRefsetRelease_AssociationSnapshot_INT_20270701.txt"));
	}

}
