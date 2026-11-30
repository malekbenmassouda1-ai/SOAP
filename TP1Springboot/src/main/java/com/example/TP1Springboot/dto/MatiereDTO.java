package com.example.TP1Springboot.dto;

import lombok.Data;

@Data
public class MatiereDTO {
    private Long id;
    private String intitule;
    private double coefficient;
    private Long enseignantId;
}
