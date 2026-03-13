package cl.usm.calculadoraspring.services;

import org.springframework.stereotype.Service;

import java.awt.*;

@Service
public class CalculadoraServices {

    public double calcular(String operacion, double n1, double n2) throws NumberFormatException{
        switch (operacion){
            case "+": return n1+n2;
            case "-": return n1-n2;
            case "*": return n1 * n2;
            case "/":{
                if (n2 == 0){
                    throw new NumberFormatException("No puedes dividir por 0");
                }
                return n1/n2;
            }
        }
        throw new NumberFormatException("operacion invalida!");
    }
}
