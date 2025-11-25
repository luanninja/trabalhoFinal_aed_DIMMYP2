
package br.edu.icev.aed.forense;

import java.util.*;

public class AnaliseForense {

    // analise bem simples, só printa falhas de login
    public static void analisar(List<String[]> dados){
        for(String[] x : dados){
            if(x.length > 2 && x[2].equals("LOGIN_FAIL")){
                System.out.println("Falha de login do IP: " + x[1]);
            }
        }
    }
}
