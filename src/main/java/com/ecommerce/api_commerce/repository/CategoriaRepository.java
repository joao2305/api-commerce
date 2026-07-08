package com.ecommerce.api_commerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ecommerce.api_commerce.entity.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Long>{
    
}
