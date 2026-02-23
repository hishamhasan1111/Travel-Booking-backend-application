package com.example.d288project.dao;

import com.example.d288project.entities.Division;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.web.bind.annotation.CrossOrigin;

@CrossOrigin(origins = "http://localhost:4200")
//@RepositoryRestResource(collectionResourceRel = "divisions", path= "divisions")
public interface DivisionRepo extends JpaRepository<Division, Long> {
}
