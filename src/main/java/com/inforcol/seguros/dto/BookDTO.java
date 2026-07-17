package com.inforcol.seguros.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookDTO {

    private String titleBook;
    private String codeBook;
    private Long authorIdBook;
    
}
