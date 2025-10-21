package com.health.repository;

import com.health.model.Category;
import org.springframework.stereotype.Repository;

@Repository
public interface ICategoryRepository extends IGenericRepository<Category, Integer> {

}