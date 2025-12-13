package com.keyin.binarytree.repository;

import com.keyin.binarytree.entity.TreeData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TreeDataRepository extends JpaRepository<TreeData, Long> {
    List<TreeData> findAllByOrderByCreatedAtDesc();
}
