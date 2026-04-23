package com.ltc.codepolislearningrediscaching.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentResponseDto implements Serializable {

    private Long id;
    private String name;
    private Double score;
}
