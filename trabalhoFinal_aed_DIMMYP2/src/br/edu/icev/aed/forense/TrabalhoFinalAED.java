
package br.edu.icev.aed.forense;

import java.util.*;

public class TrabalhoFinalAED {
    public static void main(String[] args){
        String arq = "logs.csv";
        if(args.length > 0) arq = args[0];

        List<String[]> dados = ManipulaDados.ler(arq);
        AnaliseForense.analisar(dados);

        ArvoreBinaria ab = new ArvoreBinaria();
        for(String[] x : dados){
            if(x.length > 1){
                ab.add(x[1]);
            }
        }

        System.out.println("Processo finalizado.");
    }
}
