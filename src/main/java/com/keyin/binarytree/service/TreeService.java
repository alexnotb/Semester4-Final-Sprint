package com.keyin.binarytree.service;

import com.keyin.binarytree.entity.TreeData;
import com.keyin.binarytree.model.BinarySearchTree;
import com.keyin.binarytree.repository.TreeDataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TreeService {
    
    @Autowired
    private TreeDataRepository treeDataRepository;

    /**
     * Process a list of numbers and create a BST
     */
    public TreeData processNumbers(List<Integer> numbers) {
        BinarySearchTree bst = new BinarySearchTree();
        
        for (Integer number : numbers) {
            bst.insert(number);
        }
        
        String inputNumbersStr = numbers.toString();
        String treeJSON = bst.toJSON();
        
        TreeData treeData = new TreeData(inputNumbersStr, treeJSON);
        return treeDataRepository.save(treeData);
    }

    /**
     * Get all previous tree results
     */
    public List<TreeData> getAllTrees() {
        return treeDataRepository.findAllByOrderByCreatedAtDesc();
    }

    /**
     * Get a specific tree by ID
     */
    public TreeData getTreeById(Long id) {
        return treeDataRepository.findById(id).orElse(null);
    }
}
