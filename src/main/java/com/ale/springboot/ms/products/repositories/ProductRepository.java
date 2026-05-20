package com.ale.springboot.ms.products.repositories;

import org.springframework.data.repository.CrudRepository;

import com.ale.springboot.ms.products.entities.Product;

public interface ProductRepository extends CrudRepository<Product, Long> {

}
