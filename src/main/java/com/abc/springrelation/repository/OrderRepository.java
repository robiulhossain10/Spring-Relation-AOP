package com.abc.springrelation.repository;

import com.abc.springrelation.entity.Order;
import org.springframework.data.repository.Repository;

public interface OrderRepository extends Repository<Order, Long> {
}