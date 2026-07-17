package com.inforcol.seguros.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.inforcol.seguros.dto.AuthorDTO;
import com.inforcol.seguros.service.AuthorService;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.web.bind.annotation.PostMapping;


@RestController
@AllArgsConstructor
@NoArgsConstructor
@Slf4j
public class AuthorController {

    @Autowired
    private AuthorService authorService;

    @PostMapping("/authors")
    public ResponseEntity<AuthorDTO> createAuthor(AuthorDTO authorDTO) {
        log.info("\nBookController -> \ncreateAuthor({\n  name: '" + authorDTO.getNameAuthor() + "', \n  country: '" + authorDTO.getCountryAuthor() + "'\n})");
        return ResponseEntity.ok(authorService.createAuthor(authorDTO));
    }
}
