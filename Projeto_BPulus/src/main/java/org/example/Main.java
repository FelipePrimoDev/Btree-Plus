package org.example;

public class Main {
    public static void main(String[] args) {
        Btree B_plus = new Btree();

        for(int i=5;i<100;i++)
            B_plus.inserir(i);

        /*B_plus.inserir(1);
        B_plus.inserir(4);
        B_plus.inserir(7);
        B_plus.inserir(10);
        B_plus.inserir(17);
        B_plus.inserir(21);
        B_plus.inserir(31);
        B_plus.inserir(25);
        B_plus.inserir(19);
        B_plus.inserir(20);
        B_plus.inserir(28);
        B_plus.inserir(42);

        B_plus.in_ordem();*/
        B_plus.ExibeLista();
        System.out.println("----------------------------------------");
        B_plus.Excluir(28);
        B_plus.Excluir(7);
        B_plus.Excluir(60);
        B_plus.Excluir(50);

        B_plus.in_ordem();
    }
}