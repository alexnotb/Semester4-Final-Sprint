package com.keyin.binarytree.service;

import com.keyin.binarytree.entity.TreeData;
import com.keyin.binarytree.repository.TreeDataRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Unit tests for TreeService
 * Tests business logic for processing numbers and managing tree data
 */
class TreeServiceTest {

    @Mock
    private TreeDataRepository treeDataRepository;

    @InjectMocks
    private TreeService treeService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    /**
     * Test 8: Test processNumbers creates BST and saves to database
     * Should create a binary search tree from input numbers and save it
     */
    @Test
    void testProcessNumbersCreatesBSTAndSaves() {
        // Arrange
        List<Integer> numbers = Arrays.asList(5, 3, 7, 1, 9);
        TreeData mockSavedData = new TreeData("[5, 3, 7, 1, 9]", "{\"value\":5}");
        mockSavedData.setId(1L);
        
        when(treeDataRepository.save(any(TreeData.class))).thenReturn(mockSavedData);

        // Act
        TreeData result = treeService.processNumbers(numbers);

        // Assert
        assertNotNull(result, "Result should not be null");
        assertEquals(1L, result.getId(), "Should have correct ID");
        verify(treeDataRepository, times(1)).save(any(TreeData.class));
    }

    /**
     * Test 9: Test processNumbers with single number
     * Should handle a single number correctly
     */
    @Test
    void testProcessNumbersWithSingleNumber() {
        // Arrange
        List<Integer> numbers = Arrays.asList(42);
        TreeData mockSavedData = new TreeData("[42]", "{\"value\":42}");
        
        when(treeDataRepository.save(any(TreeData.class))).thenReturn(mockSavedData);

        // Act
        TreeData result = treeService.processNumbers(numbers);

        // Assert
        assertNotNull(result, "Result should not be null");
        assertTrue(result.getTreeStructure().contains("42"), "Tree should contain the number");
        verify(treeDataRepository, times(1)).save(any(TreeData.class));
    }

    /**
     * Test 10: Test getAllTrees retrieves all trees ordered by date
     * Should return all trees from repository
     */
    @Test
    void testGetAllTreesRetrievesAllTrees() {
        // Arrange
        List<TreeData> mockTrees = Arrays.asList(
            new TreeData("[1, 2, 3]", "{}"),
            new TreeData("[5, 3, 7]", "{}")
        );
        when(treeDataRepository.findAllByOrderByCreatedAtDesc()).thenReturn(mockTrees);

        // Act
        List<TreeData> result = treeService.getAllTrees();

        // Assert
        assertNotNull(result, "Result should not be null");
        assertEquals(2, result.size(), "Should return 2 trees");
        verify(treeDataRepository, times(1)).findAllByOrderByCreatedAtDesc();
    }

    /**
     * Test 11: Test getTreeById with existing ID
     * Should return the correct tree
     */
    @Test
    void testGetTreeByIdWithExistingId() {
        // Arrange
        Long treeId = 1L;
        TreeData mockTree = new TreeData("[5, 3, 7]", "{}");
        mockTree.setId(treeId);
        when(treeDataRepository.findById(treeId)).thenReturn(Optional.of(mockTree));

        // Act
        TreeData result = treeService.getTreeById(treeId);

        // Assert
        assertNotNull(result, "Result should not be null");
        assertEquals(treeId, result.getId(), "Should return tree with correct ID");
        verify(treeDataRepository, times(1)).findById(treeId);
    }

    /**
     * Test 12: Test getTreeById with non-existing ID
     * Should return null
     */
    @Test
    void testGetTreeByIdWithNonExistingId() {
        // Arrange
        Long treeId = 999L;
        when(treeDataRepository.findById(treeId)).thenReturn(Optional.empty());

        // Act
        TreeData result = treeService.getTreeById(treeId);

        // Assert
        assertNull(result, "Result should be null for non-existing ID");
        verify(treeDataRepository, times(1)).findById(treeId);
    }
}
