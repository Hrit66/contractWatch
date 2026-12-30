package com.hritabrata.contractwatch.service;

import com.hritabrata.contractwatch.dto.CompareRequest;
import com.hritabrata.contractwatch.model.Change;
import com.hritabrata.contractwatch.model.ChangeType;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class ComparisonServiceTest {

    private final ComparisonService service = new ComparisonService();

    // Test 1: Identical contracts
    @Test
    void shouldReturnEmptyListForIdenticalContracts() {

        CompareRequest request = new CompareRequest();

        request.setOldContract(Map.of("id", "integer"));
        request.setNewContract(Map.of("id", "integer"));

        List<Change> result = service.compare(request);

        assertTrue(result.isEmpty());
    }

    // Test 2: Modified field
    @Test
    void shouldDetectModifiedField() {

        CompareRequest request = new CompareRequest();

        request.setOldContract(Map.of("id", "integer"));
        request.setNewContract(Map.of("id", "string"));

        List<Change> result = service.compare(request);

        assertEquals(1, result.size());
        assertEquals("id", result.get(0).getField());
        assertEquals("integer", result.get(0).getOldType());
        assertEquals("string", result.get(0).getNewType());
        assertEquals(ChangeType.MODIFIED, result.get(0).getChangeType());
        assertTrue(result.get(0).isBreaking());
    }

    // Test 3: Removed field
    @Test
    void shouldDetectRemovedField() {

        CompareRequest request = new CompareRequest();

        request.setOldContract(Map.of("name", "string"));
        request.setNewContract(Map.of());

        List<Change> result = service.compare(request);

        assertEquals(1, result.size());
        assertEquals("name", result.get(0).getField());
        assertEquals("string", result.get(0).getOldType());
        assertNull(result.get(0).getNewType());
        assertEquals(ChangeType.REMOVED, result.get(0).getChangeType());
        assertTrue(result.get(0).isBreaking());
    }

    // Test 4: Added field
    @Test
    void shouldDetectAddedField() {

        CompareRequest request = new CompareRequest();

        request.setOldContract(Map.of());
        request.setNewContract(Map.of("city", "string"));

        List<Change> result = service.compare(request);

        assertEquals(1, result.size());
        assertEquals("city", result.get(0).getField());
        assertNull(result.get(0).getOldType());
        assertEquals("string", result.get(0).getNewType());
        assertEquals(ChangeType.ADDED, result.get(0).getChangeType());
        assertFalse(result.get(0).isBreaking());
    }

    // Test 5: Multiple simultaneous changes
    @Test
    void shouldDetectMultipleChanges() {

        CompareRequest request = new CompareRequest();

        request.setOldContract(Map.of(
            "id", "integer",
            "name", "string",
            "age", "integer"
        ));

        request.setNewContract(Map.of(
            "id", "string",
            "name", "string",
            "city", "string"
        ));

        List<Change> result = service.compare(request);

        assertEquals(3, result.size());

        assertTrue(result.contains(
            new Change("id", "integer", "string",
                       ChangeType.MODIFIED, true)
        ));

        assertTrue(result.contains(
            new Change("age", "integer", null,
                       ChangeType.REMOVED, true)
        ));

        assertTrue(result.contains(
            new Change("city", null, "string",
                       ChangeType.ADDED, false)
        ));
    }

    // Test 6: Empty old contract
    @Test
    void shouldDetectAllFieldsAsAdded() {

        CompareRequest request = new CompareRequest();

        request.setOldContract(Map.of());

        request.setNewContract(Map.of(
            "id", "integer",
            "name", "string"
        ));

        List<Change> result = service.compare(request);

        assertEquals(2, result.size());

        assertTrue(result.contains(
            new Change("id", null, "integer",
                       ChangeType.ADDED, false)
        ));

        assertTrue(result.contains(
            new Change("name", null, "string",
                       ChangeType.ADDED, false)
        ));
    }

    // Test 7: Empty new contract
    @Test
    void shouldDetectAllFieldsAsRemoved() {

        CompareRequest request = new CompareRequest();

        request.setOldContract(Map.of(
            "id", "integer",
            "name", "string"
        ));

        request.setNewContract(Map.of());

        List<Change> result = service.compare(request);

        assertEquals(2, result.size());

        assertTrue(result.contains(
            new Change("id", "integer", null,
                       ChangeType.REMOVED, true)
        ));

        assertTrue(result.contains(
            new Change("name", "string", null,
                       ChangeType.REMOVED, true)
        ));
    }
}