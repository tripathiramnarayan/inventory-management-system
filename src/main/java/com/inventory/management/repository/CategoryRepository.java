package com.inventory.management.repository;

import com.inventory.management.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    boolean existsByCategoryCode(String categoryCode);

    boolean existsByCategoryName(String categoryName);

    List<Category> findByStatusTrue();

}
