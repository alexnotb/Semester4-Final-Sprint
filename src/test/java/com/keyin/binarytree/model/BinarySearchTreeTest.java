package com.keyin.binarytree.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for BinarySearchTree model
 * Tests tree construction, insertion, and JSON conversion
 */
class BinarySearchTreeTest {

    private BinarySearchTree bst;

    @BeforeEach
    void setUp() {
        bst = new BinarySearchTree();
    }

    /**
     * Test 13: Test inserting values into BST
     * Should correctly build a binary search tree structure
     */
    @Test
    void testInsertValues() {
        // Act
        bst.insert(5);
        bst.insert(3);
        bst.insert(7);
        bst.insert(1);
        bst.insert(9);

        // Assert
        String json = bst.toJSON();
        assertNotNull(json, "JSON should not be null");
        assertTrue(json.contains("\"value\" : 5"), "Root should be 5");
        assertTrue(json.contains("\"value\" : 3"), "Should contain 3");
        assertTrue(json.contains("\"value\" : 7"), "Should contain 7");
        assertTrue(json.contains("\"value\" : 1"), "Should contain 1");
        assertTrue(json.contains("\"value\" : 9"), "Should contain 9");
    }

    /**
     * Test 14: Test BST property - left child is smaller
     * Values less than root should go to the left
     */
    @Test
    void testBSTPropertyLeftChild() {
        // Act
        bst.insert(10);
        bst.insert(5);
        bst.insert(15);

        String json = bst.toJSON();

        // Assert
        assertTrue(json.contains("\"value\" : 10"), "Root should be 10");
        // In BST, 5 should be in the left subtree
        int indexOfRoot = json.indexOf("\"value\" : 10");
        int indexOfFive = json.indexOf("\"value\" : 5");
        assertTrue(indexOfFive > indexOfRoot, "5 should appear after root in JSON (in left subtree)");
    }

    /**
     * Test 15: Test BST property - right child is larger
     * Values greater than root should go to the right
     */
    @Test
    void testBSTPropertyRightChild() {
        // Act
        bst.insert(10);
        bst.insert(5);
        bst.insert(15);

        String json = bst.toJSON();

        // Assert
        assertTrue(json.contains("\"value\" : 10"), "Root should be 10");
        assertTrue(json.contains("\"value\" : 15"), "Should contain 15");
        // 15 should be in the right subtree
        int indexOfRoot = json.indexOf("\"value\" : 10");
        int indexOfFifteen = json.indexOf("\"value\" : 15");
        assertTrue(indexOfFifteen > indexOfRoot, "15 should appear after root in JSON (in right subtree)");
    }

    /**
     * Test 16: Test creating balanced BST
     * Should create a balanced tree from sorted numbers
     */
    @Test
    void testCreateBalancedBST() {
        // Arrange
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7);

        // Act
        BinarySearchTree balancedBST = BinarySearchTree.createBalanced(numbers);
        String json = balancedBST.toJSON();

        // Assert
        assertNotNull(json, "JSON should not be null");
        // Middle element (4) should be root in balanced tree
        assertTrue(json.contains("\"value\" : 4"), "Root should be middle element (4)");
    }

    /**
     * Test 17: Test duplicate values are not inserted
     * BST should not contain duplicate values
     */
    @Test
    void testDuplicateValuesNotInserted() {
        // Act
        bst.insert(5);
        bst.insert(5);
        bst.insert(5);

        String json = bst.toJSON();

        // Assert
        // Count occurrences of "value" : 5 in JSON
        int count = 0;
        int index = 0;
        String searchStr = "\"value\" : 5";
        while ((index = json.indexOf(searchStr, index)) != -1) {
            count++;
            index += searchStr.length();
        }
        assertEquals(1, count, "Should only have one instance of value 5");
    }

    /**
     * Test 18: Test empty tree returns empty JSON
     * An empty tree should return valid but empty JSON structure
     */
    @Test
    void testEmptyTreeJSON() {
        // Act
        String json = bst.toJSON();

        // Assert
        assertNotNull(json, "JSON should not be null");
        assertEquals("{}", json.trim(), "Empty tree should return empty JSON object");
    }

    /**
     * Test 19: Test single node tree
     * Tree with single node should work correctly
     */
    @Test
    void testSingleNodeTree() {
        // Act
        bst.insert(42);
        String json = bst.toJSON();

        // Assert
        assertNotNull(json, "JSON should not be null");
        assertTrue(json.contains("\"value\" : 42"), "Should contain the single value");
        assertTrue(json.contains("\"left\" : null"), "Left should be null");
        assertTrue(json.contains("\"right\" : null"), "Right should be null");
    }

    /**
     * Test 20: Test tree with only left children
     * Descending order should create left-skewed tree
     */
    @Test
    void testLeftSkewedTree() {
        // Act
        bst.insert(5);
        bst.insert(4);
        bst.insert(3);
        bst.insert(2);
        bst.insert(1);

        String json = bst.toJSON();

        // Assert
        assertNotNull(json, "JSON should not be null");
        assertTrue(json.contains("\"value\" : 5"), "Root should be 5");
        assertTrue(json.contains("\"value\" : 1"), "Should contain 1");
        // All nodes should be on the left
        assertFalse(json.contains("\"right\" : {"), "Should not have any right children");
    }
}
