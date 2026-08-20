/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.bookmanager;

import java.util.Scanner;
import java.util.ArrayList;

/**
 *
 * @author Administrator
 */
public class BookManager {

    public static void mostrarMenu() {
        System.out.println("--Book Manager--");
        System.out.println("1 - Cadastrar");
        System.out.println("2 - Listar livros");
        System.out.println("3 - Sair");
        System.out.println("Digite uma das opcoes");
    }

    public static void cadastrarLivro(Scanner ler, ArrayList<Livro> livros) {
            Livro livro = new Livro(); //Cria um novo Objeto livro                                                                                                                                          

            System.out.print("ID: ");
            livro.Id = Integer.parseInt(ler.nextLine());

            System.out.print("Titulo: ");
            livro.Titulo = ler.nextLine();

            System.out.print("Autor: ");
            livro.Autor = ler.nextLine();

           System.out.print("Ano: ");
           livro.Ano = Integer.parseInt(ler.nextLine());

           System.out.print("Genero: ");
           livro.Genero = ler.nextLine();

           System.out.print("Quantidade: ");
           livro.Quantidade = Integer.parseInt(ler.nextLine());

           livros.add(livro);
    }
    
    public static void listarLivros (ArrayList<Livro> livros)
            
    {for (int i = 0; i < livros.size(); i++) {

                        Livro livroAtual = livros.get(i);

                        System.out.println("Id: " + livroAtual.Id);
                        System.out.println("Titulo: " + livroAtual.Titulo);
                        System.out.println("Autor: " + livroAtual.Autor);
                        System.out.println("Ano: " + livroAtual.Ano);
                        System.out.println("Genero: " + livroAtual.Genero);
                        System.out.println("Quantidade: " + livroAtual.Quantidade);
                        System.out.println();
     }
    }

    public static void mostrarMensagem(String mensagem) {
        System.out.println(mensagem);
    }

    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        boolean executando = true;
        ArrayList<Livro> livros = new ArrayList<>();

        while (executando) {

            mostrarMenu();          
            int opcao = Integer.parseInt(ler.nextLine());

            switch (opcao) {

                case 1:
                    
                    cadastrarLivro(ler, livros);                     
                    mostrarMensagem("Livro Cadastrado com sucesso");
                    
                    break;

                case 2:
                   listarLivros(livros);
                    break;

                case 3:
                    executando = false;
                    break;

            }
        }
    }
}
