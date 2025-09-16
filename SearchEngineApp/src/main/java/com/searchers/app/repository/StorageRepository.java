package com.searchers.app.repository;

import com.searchers.app.entity.Storage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface StorageRepository extends JpaRepository<Storage, Integer> {
    
    List<Storage> findByCreatedBy(String createdBy);
    
    @Query("SELECT s FROM Storage s WHERE s.createdBy = :createdBy AND " +
           "(LOWER(s.category) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(s.area) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(s.name) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    List<Storage> searchByCreatedByAndKeyword(@Param("createdBy") String createdBy, 
                                            @Param("keyword") String keyword);
    
   
    List<Storage> findByCategoryContainingIgnoreCase(String category);
    List<Storage> findByAreaContainingIgnoreCase(String area);
    List<Storage> findByNameContainingIgnoreCase(String name);
}