
package br.edu.icev.aed.forense;

import java.util.*;
import java.io.*;

public class ManipulaDados {

    // lê o csv de forma simples
    public static List<String[]> ler(String arq){
        List<String[]> lista = new ArrayList<>();
        try{
            BufferedReader br = new BufferedReader(new FileReader(arq));
            String l;
            boolean primeira = true;
            while((l = br.readLine()) != null){
                if(primeira){ primeira = false; continue; }
                lista.add(l.split(","));
            }
            br.close();
        }catch(Exception e){
            System.out.println("Erro lendo: " + e);
        }
        return lista;
    }
}
