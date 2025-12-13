package com.keyin.binarytree.controller;

import com.keyin.binarytree.entity.TreeData;
import com.keyin.binarytree.service.TreeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Controller
public class TreeController {

    @Autowired
    private TreeService treeService;

    /**
     * Route 1: Display HTML page for entering numbers
     */
    @GetMapping("/enter-numbers")
    public String showEnterNumbersPage() {
        return "enter-numbers";
    }

    /**
     * Route 2: Process numbers and create BST
     */
    @PostMapping("/process-numbers")
    public String processNumbers(@RequestParam("numbers") String numbersInput, Model model) {
        try {
            // Parse the comma-separated numbers
            List<Integer> numbers = Arrays.stream(numbersInput.split(","))
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .map(Integer::parseInt)
                    .collect(Collectors.toList());

            if (numbers.isEmpty()) {
                model.addAttribute("error", "Please enter at least one number");
                return "enter-numbers";
            }

            // Process the numbers and create BST
            TreeData treeData = treeService.processNumbers(numbers);
            
            model.addAttribute("inputNumbers", numbers);
            model.addAttribute("treeJson", treeData.getTreeStructure());
            model.addAttribute("treeId", treeData.getId());
            
            return "tree-result";
        } catch (NumberFormatException e) {
            model.addAttribute("error", "Invalid input. Please enter numbers separated by commas.");
            return "enter-numbers";
        }
    }

    /**
     * Route 3: Display previous trees from database
     */
    @GetMapping("/previous-trees")
    public String showPreviousTrees(Model model) {
        List<TreeData> previousTrees = treeService.getAllTrees();
        model.addAttribute("trees", previousTrees);
        return "previous-trees";
    }

    /**
     * API endpoint to get tree by ID (for AJAX requests)
     */
    @GetMapping("/api/tree/{id}")
    @ResponseBody
    public ResponseEntity<TreeData> getTreeById(@PathVariable Long id) {
        TreeData tree = treeService.getTreeById(id);
        if (tree != null) {
            return ResponseEntity.ok(tree);
        }
        return ResponseEntity.notFound().build();
    }
}
