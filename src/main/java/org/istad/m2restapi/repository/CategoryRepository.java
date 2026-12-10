package org.istad.m2restapi.repository;

import jakarta.transaction.Transactional;
import org.istad.m2restapi.model.Category;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CategoryRepository extends JpaRepository<Category, Integer> {

    @Transactional
    @Modifying
    @Query("update Category c set c.icon = :icon where c.id = :id")
    void updateCategoryIcon(Integer id , String icon);

    @Query("SELECT c FROM Category c WHERE LOWER(c.name) LIKE %?#{[0].toLowerCase()}%")
    List<Category> filterCategories(String name, Sort sort);

}
