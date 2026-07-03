package org.example;

public class No implements Definicao {

    private int vInfo[];
    private No vLig[];
    private No ant,prox;
    private int tl;

    public No() {
        vInfo = new int[m+1];
        vLig = new No[m+2];
        ant = null;
        prox = null;
        tl = 0;
    }
    public No(int info,No anterior,No proximo){
        this();
        vInfo[0] = info;
        ant = anterior;
        prox = proximo;
        tl = 1;
    }

    public void Remanejar(int pos)
    {
        vLig[tl + 1] = vLig[tl];
        for (int i = tl; i > pos; i--) {
            vInfo[i] = vInfo[i - 1];
            vLig[i] = vLig[i - 1];
        }
        vLig[pos] = null;
    }
    public void RemanejaExcluindo(int pos)
    {
        for(int i = pos; i< tl; i++)
            vInfo[i] = vInfo[i +1];
    }
    public int procurarPosicaoDuplicado(int info) {
        int pos = 0;
        while (pos < tl && info > vInfo[pos])
            pos++;
        return pos;
    }
    public int ProcurarPosicao(int elemento)
    {
        int i =0;
        boolean flag = false;
        while(i < tl && !flag)
        {
            if(elemento < vInfo[i])
                flag = true;
            else
                i++;
        }
        return i;
    }
    public int getvInfo(int pos) {
        return vInfo[pos];
    }

    public void setvInfo(int pos,int Info) {
        this.vInfo[pos] = Info;
    }

    public No getvLig(int pos) {
        return vLig[pos];
    }

    public void setvLig(int pos,No vLig) {
        this.vLig[pos] = vLig;
    }

    public No getAnt() {
        return ant;
    }

    public void setAnt(No ant) {
        this.ant = ant;
    }

    public No getProx() {
        return prox;
    }

    public void setProx(No prox) {
        this.prox = prox;
    }

    public int getTl() {
        return tl;
    }

    public void setTl(int tl) {
        this.tl = tl;
    }
}
