package com.edutech.progressive.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.edutech.progressive.entity.Product;

@Repository 
public interface ProductRepository extends JpaRepository<Product,Integer> {
     Product findByProductId(int productId);

    List<Product> findAllByWarehouse_WarehouseId(int warehouseId);
}
