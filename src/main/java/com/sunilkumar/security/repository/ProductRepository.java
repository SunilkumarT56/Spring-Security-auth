package com.sunilkumar.security.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import com.sunilkumar.security.model.Product;


public interface ProductRepository extends JpaRepository<Product, Long> {}

