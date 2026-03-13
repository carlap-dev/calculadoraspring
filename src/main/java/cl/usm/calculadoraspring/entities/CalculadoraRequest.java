package cl.usm.calculadoraspring.entities;

//Logica de Negocio

import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor

public class CalculadoraRequest {

    private String operacion;
    private double n1;
    private double n2;

}
