package com.abc.springrelation.repository;

import com.abc.springrelation.entity.Products;
import org.springframework.data.repository.Repository;

public interface ProductRepository extends Repository<Products, Long> {
}