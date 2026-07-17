package com.inforcol.seguros.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.inforcol.seguros.model.AuthorModel;

public interface AuthorRepository extends JpaRepository<AuthorModel, Long>{

}
