package com.keyin.binarytree.controller;

import com.keyin.binarytree.entity.TreeData;
import com.keyin.binarytree.service.TreeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.ui.Model;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Unit tests for TreeController
 * Tests the three main routes: /enter-numbers, /process-numbers, and /previous-trees
 */
class TreeControllerTest {

    @Mock
    private TreeService treeService;

    @Mock
    private Model model;

    @InjectMocks
    private TreeController treeController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    /**
     * Test 1: Test GET /enter-numbers route
     * Should return the enter-numbers view
     */
    @Test
    void testShowEnterNumbersPage() {
        String viewName = treeController.showEnterNumbersPage();
        assertEquals("enter-numbers", viewName, "Should return enter-numbers view");
    }

    /**
     * Test 2: Test POST /process-numbers with valid input
     * Should process numbers and return tree-result view
     */
    @Test
    void testProcessNumbersWithValidInput() {
        // Arrange
        String numbersInput = "5, 3, 7, 1, 9";
        TreeData mockTreeData = new TreeData("[5, 3, 7, 1, 9]", "{\"root\":{\"value\":5}}");
        mockTreeData.setId(1L);
        
        when(treeService.processNumbers(any(List.class))).thenReturn(mockTreeData);

        // Act
        String viewName = treeController.processNumbers(numbersInput, model);

        // Assert
        assertEquals("tree-result", viewName, "Should return tree-result view");
        verify(treeService, times(1)).processNumbers(any(List.class));
        verify(model, times(1)).addAttribute(eq("inputNumbers"), any(List.class));
        verify(model, times(1)).addAttribute(eq("treeJson"), anyString());
        verify(model, times(1)).addAttribute(eq("treeId"), eq(1L));
    }

    /**
     * Test 3: Test POST /process-numbers with invalid input
     * Should return enter-numbers view with error message
     */
    @Test
    void testProcessNumbersWithInvalidInput() {
        // Arrange
        String invalidInput = "abc, def, xyz";

        // Act
        String viewName = treeController.processNumbers(invalidInput, model);

        // Assert
        assertEquals("enter-numbers", viewName, "Should return enter-numbers view on error");
        verify(model, times(1)).addAttribute(eq("error"), anyString());
        verify(treeService, never()).processNumbers(any(List.class));
    }

    /**
     * Test 4: Test POST /process-numbers with empty input
     * Should return enter-numbers view with error message
     */
    @Test
    void testProcessNumbersWithEmptyInput() {
        // Arrange
        String emptyInput = "";

        // Act
        String viewName = treeController.processNumbers(emptyInput, model);

        // Assert
        assertEquals("enter-numbers", viewName, "Should return enter-numbers view on empty input");
        verify(model, times(1)).addAttribute(eq("error"), anyString());
        verify(treeService, never()).processNumbers(any(List.class));
    }

    /**
     * Test 5: Test GET /previous-trees route
     * Should retrieve all trees from service and return previous-trees view
     */
    @Test
    void testShowPreviousTrees() {
        // Arrange
        List<TreeData> mockTrees = Arrays.asList(
            new TreeData("[1, 2, 3]", "{\"root\":{\"value\":1}}"),
            new TreeData("[5, 3, 7]", "{\"root\":{\"value\":5}}")
        );
        when(treeService.getAllTrees()).thenReturn(mockTrees);

        // Act
        String viewName = treeController.showPreviousTrees(model);

        // Assert
        assertEquals("previous-trees", viewName, "Should return previous-trees view");
        verify(treeService, times(1)).getAllTrees();
        verify(model, times(1)).addAttribute("trees", mockTrees);
    }

    /**
     * Test 6: Test API endpoint /api/tree/{id} with existing tree
     * Should return the tree data
     */
    @Test
    void testGetTreeByIdWithExistingTree() {
        // Arrange
        Long treeId = 1L;
        TreeData mockTreeData = new TreeData("[5, 3, 7]", "{\"root\":{\"value\":5}}");
        mockTreeData.setId(treeId);
        when(treeService.getTreeById(treeId)).thenReturn(mockTreeData);

        // Act
        var response = treeController.getTreeById(treeId);

        // Assert
        assertTrue(response.getStatusCode().is2xxSuccessful(), "Should return 200 OK");
        assertNotNull(response.getBody(), "Response body should not be null");
        assertEquals(treeId, response.getBody().getId(), "Should return correct tree");
        verify(treeService, times(1)).getTreeById(treeId);
    }

    /**
     * Test 7: Test API endpoint /api/tree/{id} with non-existing tree
     * Should return 404 Not Found
     */
    @Test
    void testGetTreeByIdWithNonExistingTree() {
        // Arrange
        Long treeId = 999L;
        when(treeService.getTreeById(treeId)).thenReturn(null);

        // Act
        var response = treeController.getTreeById(treeId);

        // Assert
        assertTrue(response.getStatusCode().is4xxClientError(), "Should return 404 Not Found");
        assertNull(response.getBody(), "Response body should be null");
        verify(treeService, times(1)).getTreeById(treeId);
    }
}
