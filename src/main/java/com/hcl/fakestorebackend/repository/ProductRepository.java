
package com.hcl.fakestorebackend.repository;

import com.hcl.fakestorebackend.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {

}
