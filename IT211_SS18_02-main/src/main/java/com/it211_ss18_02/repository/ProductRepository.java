package com.it211_ss18_02.repository;

import com.it211_ss18_02.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Long> {
}
