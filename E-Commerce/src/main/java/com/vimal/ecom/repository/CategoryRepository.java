package com.vimal.ecom.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vimal.ecom.model.Category;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long>{

}
