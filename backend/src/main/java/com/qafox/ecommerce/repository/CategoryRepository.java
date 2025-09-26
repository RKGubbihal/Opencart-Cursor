package com.qafox.ecommerce.repository;

import com.qafox.ecommerce.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    
    List<Category> findByIsActiveTrue();
    
    List<Category> findByParentIsNullAndIsActiveTrue();
    
    List<Category> findByParentIdAndIsActiveTrue(Long parentId);
    
    @Query("SELECT c FROM Category c WHERE c.name LIKE %:name% AND c.isActive = true")
    List<Category> findByNameContaining(@Param("name") String name);
    
    Optional<Category> findByName(String name);
    
    @Query("SELECT c FROM Category c WHERE c.parent IS NULL AND c.isActive = true ORDER BY c.name")
    List<Category> findRootCategories();
}
