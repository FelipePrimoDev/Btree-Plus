package org.example;

public class Btree implements Definicao{

    private No Raiz;


    public No NavegarAteFolha(int elemento)
    {
        No aux = Raiz;
        int pos;

        pos = aux.ProcurarPosicao(elemento);
        while(aux.getvLig(pos) != null)
        {
            aux = aux.getvLig(pos);
            pos =  aux.ProcurarPosicao(elemento);
        }

        return aux;
    }

    public No LocalizaPai(No folha,int elemento)
    {
        No pai = Raiz;
        No aux = pai;
        if(Raiz !=  folha)
        {
            int pos = aux.ProcurarPosicao(elemento);
            while(aux.getvLig(pos) != null && aux != folha)
            {
                pai = aux;
                aux = aux.getvLig(pos);
                pos = aux.ProcurarPosicao(elemento);
            }
        }
        else
            return folha;
        return pai;
    }

    public No BuscaIrmaD(int pos,No pai)
    {
        return pai.getvLig(pos);
    }
    public No BuscaIrmaE(int pos,No pai)
    {
        return pai.getvLig(pos);
    }

    public void in_ordem()
    {
        in_ordem(Raiz);
    }
    private void in_ordem(No raiz)
    {
        if(raiz != null)
        {
            for(int i=0; i<raiz.getTl(); i++)
            {
                in_ordem(raiz.getvLig(i));
                System.out.println(raiz.getvInfo(i));
            }
            in_ordem(raiz.getvLig(raiz.getTl()));
        }
    }

    public void ExibeLista()
    {
        No ant = null;
        No prox = Raiz;
        while(prox != null)
        {
            ant = prox;
            prox = prox.getvLig(0);
        }
        while(ant != null)
        {
            for(int i= 0; i<ant.getTl(); i++)
                System.out.println(ant.getvInfo(i));

            ant = ant.getProx();
        }

    }
    public void Split(No folha ,No pai)
    {
        No irmaD,irmaE,cx1= new No(),cx2 = new No(), esq, dir;
        int i;
        int meio = (int)Math.ceil(m/2.0);

        for(i=0; i<meio; i++)
        {
            cx1.setvInfo(i,folha.getvInfo(i));
            cx1.setTl(cx1.getTl()+1);
            cx1.setvLig(i,folha.getvLig(i));

        }
        cx1.setvLig(meio,folha.getvLig(meio));
        for(i = meio; i < m+1; i++)
        {
            cx2.setvInfo(i-(int)Math.ceil(m/2.0),folha.getvInfo(i));
            cx2.setTl(cx2.getTl()+1);
            cx2.setvLig(i-(int)Math.ceil(m/2.0),folha.getvLig(i));
        }
        cx2.setvLig(i-(int)Math.ceil(m/2.0),folha.getvLig(i));
        cx1.setProx(cx2);
        cx2.setAnt(cx1);
        if(folha == pai)
        {
            folha.setvInfo(0,cx2.getvInfo(0));
            folha.setvLig(0,cx1);
            folha.setvLig(1,cx2);
            folha.setTl(1);
            Raiz = folha;
        }
        else
        {
            int pos = pai.ProcurarPosicao(cx2.getvInfo(0));
            pai.Remanejar(pos);
            pai.setvInfo(pos,cx2.getvInfo(0));
            if(pos > 0 && pai.getvLig(pos-1).getvLig(0) == null)
            {
                irmaE = pai.getvLig(pos-1);
                irmaE.setProx(cx1);
                cx1.setAnt(irmaE);
            }
            if(pos < pai.getTl() -1 && pai.getvLig(pos+1).getvLig(pos+2) == null)
            {
                irmaD = pai.getvLig(pos+2);
                irmaD.setAnt(cx2);
                cx2.setProx(irmaD);
            }
            pai.setvLig(pos,cx1);
            pai.setvLig(pos+1,cx2);
            pai.setTl(pai.getTl()+1);

            if(pai.getTl() > m)
            {
                folha = pai;
                pai = LocalizaPai(folha,folha.getvInfo(0));
                Split(folha,pai);
            }
        }
    }
    public No BuscarFolha(int elemento)
    {
        boolean flag = false;
        No ant = Raiz, prox;
        prox = ant;
        while(prox != null)
        {
            ant = prox;
            prox = prox.getvLig(0);
        }
        while(ant != null && !flag)
        {
            for(int i=0; i < ant.getTl(); i++)
            {
                if(ant.getvInfo(i) == elemento)
                {
                    flag = true;
                }
            }
        }
        return ant;
    }
    public No Busca(int info)
    {
        No no = Raiz;
        int pos;
        boolean flag = false;
        while (no.getvLig(0) != null && !flag) {
            pos = no.procurarPosicaoDuplicado(info);
            if (pos < no.getTl() && (info == no.getvInfo(pos)))
                flag = true;
            else
                no = no.getvLig(pos);
        }
        return no;
    }
    public int PosicaoNoPai(No filho, No pai) {
        for (int i = 0; i <= pai.getTl(); i++) {
            if (pai.getvLig(i) == filho) {
                return i;
            }
        }
        return -1;
    }
    public void Excluir(int elemento) {
        if (Raiz == null) return;

        No folha = NavegarAteFolha(elemento);
        int pos = folha.ProcurarPosicao(elemento) - 1;

        // Verifica se o elemento realmente existe na folha
        if (pos >= 0 && pos < folha.getTl() && folha.getvInfo(pos) == elemento) {
            folha.RemanejaExcluindo(pos);
            folha.setTl(folha.getTl() - 1);

            if (folha == Raiz) {
                if (Raiz.getTl() == 0) {
                    Raiz = null;
                }
                return;
            }

            // Se feriu a regra de ocupação mínima
            int limite = (int) Math.ceil((double) m / 2) - 1;
            if (folha.getTl() < limite) {
                redistribuirConcatenar(folha);
            } else {
                // Mesmo sem desbalancear, se excluiu o primeiro elemento da folha, atualiza o pai
                if (pos == 0 && folha.getTl() > 0) {
                    No pai = LocalizaPai(folha, elemento);
                    int posPai = PosicaoNoPai(folha, pai);
                    if (posPai > 0) {
                        pai.setvInfo(posPai - 1, folha.getvInfo(0));
                    }
                }
            }
        }
    }

    public void redistribuirConcatenar(No folha) {
        No irmaD = null, irmaE = null;
        No pai = LocalizaPai(folha, folha.getTl() > 0 ? folha.getvInfo(0) : 0);
        int pospai = PosicaoNoPai(folha, pai);

        int limite = (int) Math.ceil((double) m / 2) - 1;

        if(pospai > 0)
        {
            irmaE = pai.getvLig(pospai - 1);
        }
        if(pospai < pai.getTl())
        {
            irmaD = pai.getvLig(pospai + 1);
        }

        //REDISTRIBUIÇÃO COM A IRMÃ ESQUERDA
        if (irmaE != null && irmaE.getTl() > limite) {
            if (folha.getvLig(0) == null)
            {
                folha.Remanejar(0);
                folha.setvInfo(0, irmaE.getvInfo(irmaE.getTl() - 1));
                folha.setTl(folha.getTl() + 1);
                irmaE.setTl(irmaE.getTl() - 1);
                pai.setvInfo(pospai - 1, folha.getvInfo(0));
            }
            else
            {
                folha.Remanejar(0);
                folha.setvInfo(0, pai.getvInfo(pospai - 1));
                folha.setvLig(0, irmaE.getvLig(irmaE.getTl())); // Pega o ponteiro da irmã
                folha.setTl(folha.getTl() + 1);

                pai.setvInfo(pospai - 1, irmaE.getvInfo(irmaE.getTl() - 1));
                irmaE.setTl(irmaE.getTl() - 1);
            }
        }
        //REDISTRIBUIÇÃO COM A IRMÃ DIREITA
        else
        if(irmaD != null && irmaD.getTl() > limite)
        {
            if (folha.getvLig(0) == null) {
                folha.setvInfo(folha.getTl(), irmaD.getvInfo(0));
                folha.setTl(folha.getTl() + 1);
                irmaD.RemanejaExcluindo(0);
                irmaD.setTl(irmaD.getTl() - 1);
                pai.setvInfo(pospai, irmaD.getvInfo(0));
            }
            else
            {
                folha.setvInfo(folha.getTl(), pai.getvInfo(pospai));
                folha.setvLig(folha.getTl() + 1, irmaD.getvLig(0));
                folha.setTl(folha.getTl() + 1);

                pai.setvInfo(pospai, irmaD.getvInfo(0));

                //Remaneja chaves e ponteiros na irmã direita
                irmaD.RemanejaExcluindo(0);
                for (int i = 0; i <= irmaD.getTl(); i++) {
                    irmaD.setvLig(i, irmaD.getvLig(i + 1));
                }
                irmaD.setTl(irmaD.getTl() - 1);
            }
        }
        //CONCATENAÇÃO COM A IRMÃ ESQUERDA
        else
        if(irmaE != null) {
            if(folha.getvLig(0) == null)
            {
                for (int i = 0; i < folha.getTl(); i++)
                {
                    irmaE.setvInfo(irmaE.getTl(), folha.getvInfo(i));
                    irmaE.setTl(irmaE.getTl() + 1);
                }
                irmaE.setProx(folha.getProx());
                if(folha.getProx() != null)
                {
                    folha.getProx().setAnt(irmaE);
                }
                pai.RemanejaExcluindo(pospai - 1);
                // Ajusta os ponteiros do pai
                for (int i = pospai; i <= pai.getTl(); i++)
                {
                    pai.setvLig(i, pai.getvLig(i + 1));
                }
                pai.setTl(pai.getTl() - 1);
            }
            else
            {
                irmaE.setvInfo(irmaE.getTl(), pai.getvInfo(pospai - 1));
                irmaE.setvLig(irmaE.getTl() + 1, folha.getvLig(0));
                irmaE.setTl(irmaE.getTl() + 1);

                for (int i = 0; i < folha.getTl(); i++) {
                    irmaE.setvInfo(irmaE.getTl(), folha.getvInfo(i));
                    irmaE.setvLig(irmaE.getTl() + 1, folha.getvLig(i + 1));
                    irmaE.setTl(irmaE.getTl() + 1);
                }

                pai.RemanejaExcluindo(pospai - 1);
                for (int i = pospai; i <= pai.getTl(); i++)
                {
                    pai.setvLig(i, pai.getvLig(i + 1));
                }
                pai.setTl(pai.getTl() - 1);
            }
        }
        //CONCATENAÇÃO COM A IRMÃ DIREITA
        else
        if (irmaD != null)
        {
            if (folha.getvLig(0) == null) {
                for (int i = 0; i < irmaD.getTl(); i++)
                {
                    folha.setvInfo(folha.getTl(), irmaD.getvInfo(i));
                    folha.setTl(folha.getTl() + 1);
                }
                folha.setProx(irmaD.getProx());
                if (irmaD.getProx() != null)
                {
                    irmaD.getProx().setAnt(folha);
                }
                pai.RemanejaExcluindo(pospai);
                for (int i = pospai + 1; i <= pai.getTl(); i++)
                {
                    pai.setvLig(i, pai.getvLig(i + 1));
                }
                pai.setTl(pai.getTl() - 1);
            }
            else {
                folha.setvInfo(folha.getTl(), pai.getvInfo(pospai));
                folha.setvLig(folha.getTl() + 1, irmaD.getvLig(0));
                folha.setTl(folha.getTl() + 1);

                for (int i = 0; i < irmaD.getTl(); i++)
                {
                    folha.setvInfo(folha.getTl(), irmaD.getvInfo(i));
                    folha.setvLig(folha.getTl() + 1, irmaD.getvLig(i + 1));
                    folha.setTl(folha.getTl() + 1);
                }

                pai.RemanejaExcluindo(pospai);
                for (int i = pospai + 1; i <= pai.getTl(); i++)
                {
                    pai.setvLig(i, pai.getvLig(i + 1));
                }
                pai.setTl(pai.getTl() - 1);
            }
        }

        // Verificação da Raiz e recursão para subida na árvore
        if (pai == Raiz && pai.getTl() == 0)
        {
            if (irmaE != null)
                Raiz = irmaE;
            else
                if (irmaD != null) Raiz = irmaD;
            else
                Raiz = folha;
        }
        else
        if (pai != Raiz && pai.getTl() < limite)
        {
            redistribuirConcatenar(pai);
        }
    }
    public void inserir(int elemento){

        No folha,pai;

        if(Raiz==null){
            Raiz=new No(elemento,null,null);
        }
        else {
            folha = NavegarAteFolha(elemento);
            int pos = folha.ProcurarPosicao(elemento);
            folha.Remanejar(pos);
            folha.setvInfo(pos,elemento);
            folha.setTl(folha.getTl()+1);
            if(folha.getTl() > m)
            {
                pai = LocalizaPai(folha,elemento);
                Split(folha, pai);
            }
        }
    }
}
