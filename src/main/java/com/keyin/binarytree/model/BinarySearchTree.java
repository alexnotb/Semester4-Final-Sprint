package com.keyin.binarytree.model;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.util.ArrayList;
import java.util.List;

public class BinarySearchTree {
    private Node root;
    private List<Integer> inputNumbers;

    public BinarySearchTree() {
        this.root = null;
        this.inputNumbers = new ArrayList<>();
    }

    /**
     * Insert a value into the binary search tree
     */
    public void insert(Integer value) {
        inputNumbers.add(value);
        root = insertRecursive(root, value);
    }

    private Node insertRecursive(Node current, Integer value) {
        if (current == null) {
            return new Node(value);
        }

        if (value < current.getValue()) {
            current.setLeft(insertRecursive(current.getLeft(), value));
        } else if (value > current.getValue()) {
            current.setRight(insertRecursive(current.getRight(), value));
        }
        // If value equals current value, we don't insert duplicates

        return current;
    }

    /**
     * Convert the tree to a JSON string representation
     */
    public String toJSON() {
        if (root == null) {
            return "{}";
        }
        
        ObjectMapper mapper = new ObjectMapper();
        try {
            ObjectNode rootNode = buildJSONTree(root, mapper);
            return mapper.writerWithDefaultPrettyPrinter().writeValueAsString(rootNode);
        } catch (Exception e) {
            return "{}";
        }
    }

    private ObjectNode buildJSONTree(Node node, ObjectMapper mapper) {
        ObjectNode jsonNode = mapper.createObjectNode();
        
        if (node == null) {
            return null;
        }

        jsonNode.put("value", node.getValue());
        
        ObjectNode leftNode = buildJSONTree(node.getLeft(), mapper);
        ObjectNode rightNode = buildJSONTree(node.getRight(), mapper);
        
        if (leftNode != null) {
            jsonNode.set("left", leftNode);
        } else {
            jsonNode.putNull("left");
        }
        
        if (rightNode != null) {
            jsonNode.set("right", rightNode);
        } else {
            jsonNode.putNull("right");
        }

        return jsonNode;
    }

    /**
     * Create a balanced BST from sorted array (bonus feature)
     */
    public static BinarySearchTree createBalanced(List<Integer> numbers) {
        BinarySearchTree tree = new BinarySearchTree();
        List<Integer> sorted = new ArrayList<>(numbers);
        sorted.sort(Integer::compareTo);
        tree.root = tree.buildBalancedTree(sorted, 0, sorted.size() - 1);
        tree.inputNumbers = new ArrayList<>(numbers);
        return tree;
    }

    private Node buildBalancedTree(List<Integer> sorted, int start, int end) {
        if (start > end) {
            return null;
        }

        int mid = start + (end - start) / 2;
        Node node = new Node(sorted.get(mid));
        node.setLeft(buildBalancedTree(sorted, start, mid - 1));
        node.setRight(buildBalancedTree(sorted, mid + 1, end));
        return node;
    }

    public Node getRoot() {
        return root;
    }

    public List<Integer> getInputNumbers() {
        return inputNumbers;
    }
}
