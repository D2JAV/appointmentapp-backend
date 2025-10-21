package com.health.repository;

import com.health.model.Product;
import org.springframework.stereotype.Repository;

 @Repository
public interface IProductRepository extends IGenericRepository<Product, Integer> {

}