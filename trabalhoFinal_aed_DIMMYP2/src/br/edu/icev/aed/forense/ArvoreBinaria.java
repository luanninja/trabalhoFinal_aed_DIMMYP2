
package br.edu.icev.aed.forense;

public class ArvoreBinaria {

    private NoArvore r;

    // inserção bem simples
    public void add(String v){
        r = addRec(r, v);
    }

    private NoArvore addRec(NoArvore n, String v){
        if(n == null) return new NoArvore(v);
        if(v.compareTo(n.v) < 0) n.e = addRec(n.e, v);
        else n.d = addRec(n.d, v);
        return n;
    }

    public boolean tem(String v){
        NoArvore p = r;
        while(p != null){
            if(v.equals(p.v)) return true;
            if(v.compareTo(p.v) < 0) p.e = p.e;
            p = (v.compareTo(p.v) < 0) ? p.e : p.d;
        }
        return false;
    }
}
