package com.example.d288project.dao;

import com.example.d288project.entities.Cart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.web.bind.annotation.CrossOrigin;

@CrossOrigin(origins = "http://localhost:4200")
//@RepositoryRestResource(collectionResourceRel = "carts", path= "carts")
public interface CartRepo extends JpaRepository<Cart, Long> {
}
