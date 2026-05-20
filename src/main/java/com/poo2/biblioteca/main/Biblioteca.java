package com.poo2.biblioteca.main;

import com.poo2.biblioteca.classes.*;
import java.util.*;
import java.util.concurrent.*;
import com.poo2.biblioteca.enums.*;
/**
 *
 * Feito por:
 * Caio Corrêa Castro
 * Felipe Silva Nunes
 * Paulo Vinicius Ruffini Azevedo
 */
public class Biblioteca {

    public static void main(String[] args) {
        try{
            Scanner sc = new Scanner(System.in); 
            List<Item> Itens = new ArrayList<Item>();
            int menu;
            System.out.println("|-------------|SEJA BEM VINDO|-------------|");        
            do {
                System.out.print("\033[H\033[2J");  
                System.out.flush();  
                System.out.println("|-------------|MENU DA BIBLIOTECA|-------------| ");
                System.out.println();
                System.out.println("1. \t Adicionar novo item");
                System.out.println("2. \t Listar todos itens");
                System.out.println("3. \t Pesquisar item");
                System.out.println("4. \t Imprimir ficha catalografica");
                System.out.println("5. \t Realizar emprestimo de item");
                System.out.println("6. \t Realizar devolucao de item");
                System.out.println("7. \t Remover item");
                System.out.println("0. \t Sair");
                System.out.println();

                menu = sc.nextInt();

                switch(menu){
                    case 1 ->{
                        int subMenu, id = 0;
                        do{
                            id += 1;
                            System.out.print("\033[H\033[2J");  
                            System.out.flush();  
                            System.out.println("|-------------|MENU DE ADICAO DE ITENS|-------------| ");
                            System.out.println();
                            System.out.println("1. \t Adicionar novo Cartaz");
                            System.out.println("2. \t Adicionar novo Livro");
                            System.out.println("3. \t Adicionar novo Mapa");
                            System.out.println("4. \t Adicionar nova Midia");
                            System.out.println("5. \t Adicionar novo Periodico");
                            System.out.println("6. \t Adicionar novo Relatorio");
                            System.out.println("7. \t Adicionar novo TCC");
                            System.out.println("0. \t Sair");
                            System.out.println();

                            subMenu = sc.nextInt();
                            
                            if(subMenu != 0){    
                                sc.nextLine();
                                System.out.println("Digite o primeiro autor:");
                                String Autor_1 = sc.nextLine();
                                System.out.println("Digite o segundo autor:");
                                String Autor_2 = sc.nextLine();
                                System.out.println("Digite o titulo:");
                                String TituloObra = sc.nextLine();
                                System.out.println("Digite a edicao:");
                                int Edicao = sc.nextInt();
                                System.out.println("Digite a cidade:");
                                sc.nextLine();
                                String Cidade = sc.nextLine();
                                System.out.println("Digite o(a) editora:");
                                String Editora = sc.nextLine();
                                System.out.println("Digite o ano:");
                                int Ano = sc.nextInt();
                                System.out.println("Digite o numero de paginas:");
                                sc.nextLine();
                                int NumeroPag = sc.nextInt();
                                System.out.println("Digite o tamanho:");
                                sc.nextLine();
                                double Tamanho = sc.nextDouble();
                                System.out.println("Digite o ISBN:");
                                sc.nextLine();
                                int ISBN = sc.nextInt();
                                System.out.println("Digite o CDU:");
                                sc.nextLine();
                                int CDU = sc.nextInt();
                                System.out.println("Digite o assunto:");
                                sc.nextLine();
                                String Assunto = sc.nextLine();
                                System.out.println("Digite a primeira palavra-chave:");
                                String PalavraChave_1 = sc.nextLine();
                                System.out.println("Digite a segunda palavra-chave:");
                                String PalavraChave_2 = sc.nextLine();
                                System.out.println("Digite o titulo:");
                                String Titulo = sc.nextLine();
                                System.out.println("Digite a quantidade:");
                                int Quantidade = sc.nextInt();
                                sc.nextLine();
                                switch (subMenu) {
                                    case 1 ->{
                                        System.out.println("Digite o tema:");
                                        String Tema = sc.nextLine();
                                        System.out.println("Digite o projeto:");
                                        String Projeto = sc.nextLine();
                                        System.out.println("Digite a empresa:");
                                        String Empresa = sc.nextLine();
                                        EnumItem TipoItem = EnumItem.Cartaz;
                                        Itens.add(new Cartaz(id,Autor_1,Autor_2,TituloObra,Edicao,Cidade,Editora,Ano,NumeroPag,Tamanho,ISBN,CDU,Assunto,PalavraChave_1,PalavraChave_2,Titulo,Quantidade,TipoItem,Tema,Projeto,Empresa));
                                    }
                                    case 2 ->{
                                        System.out.println("Digite o tipo da capa:");
                                        String TipoCapa = sc.nextLine();
                                        System.out.println("Digite a serie do livro:");
                                        String Serie = sc.nextLine();
                                        EnumItem TipoItem = EnumItem.Livro;
                                        Itens.add(new Livro(id,Autor_1,Autor_2,TituloObra,Edicao,Cidade,Editora,Ano,NumeroPag,Tamanho,ISBN,CDU,Assunto,PalavraChave_1,PalavraChave_2,Titulo,Quantidade,TipoItem,TipoCapa,Serie));
                                    }
                                    case 3 ->{
                                        System.out.println("Digite o pais:");
                                        String Pais = sc.nextLine();
                                        System.out.println("Digite a cor:");
                                        String Cor = sc.nextLine();
                                        System.out.println("Digite a area:");
                                        sc.nextLine();
                                        double Area = sc.nextDouble();
                                        EnumItem TipoItem = EnumItem.Mapa;
                                        Itens.add(new Mapa(id,Autor_1,Autor_2,TituloObra,Edicao,Cidade,Editora,Ano,NumeroPag,Tamanho,ISBN,CDU,Assunto,PalavraChave_1,PalavraChave_2,Titulo,Quantidade,TipoItem,Pais,Cor,Area));
                                    }
                                    case 4 ->{
                                        System.out.println("Digite o tipo:");
                                        String Tipo = sc.nextLine();
                                        System.out.println("Digite a duracao:");
                                        double Duracao = sc.nextDouble();
                                        System.out.println("Digite a notas:");
                                        sc.nextLine();
                                        int Nota = sc.nextInt();
                                        EnumItem TipoItem = EnumItem.Midia;
                                        System.out.println("Digite o tipo de midia:\n1.CD\n2.DVD\n3.VHS");
                                        sc.nextLine();
                                        int Tmidia = sc.nextInt();
                                        EnumMidia TipoMidia;
                                        switch(Tmidia){
                                            case 1 ->{
                                                TipoMidia = EnumMidia.CD;
                                            }
                                            case 2 ->{
                                                TipoMidia = EnumMidia.DVD;
                                            }
                                            case 3 ->{
                                                TipoMidia = EnumMidia.VHS;
                                            }
                                            default ->
                                                throw new AssertionError();
                                        }
                                        Itens.add(new Midia(id,Autor_1,Autor_2,TituloObra,Edicao,Cidade,Editora,Ano,NumeroPag,Tamanho,ISBN,CDU,Assunto,PalavraChave_1,PalavraChave_2,Titulo,Quantidade,TipoItem,Tipo,Duracao,Nota,TipoMidia));
                                    }
                                    case 5 ->{
                                        System.out.println("Digite a periodicidade:");
                                        String Periodicidade = sc.nextLine();
                                        System.out.println("Digite o dia da semana:");
                                        String DiaSemana = sc.nextLine();
                                        System.out.println("Digite o tipo de periodico:\n1.Jornais\n2.Revistas");
                                        int Tperiodico = sc.nextInt();
                                        EnumPeriodico TipoPeriodico;
                                        switch(Tperiodico){
                                            case 1 ->{
                                                TipoPeriodico = EnumPeriodico.Jornais;
                                            }
                                            case 2 ->{
                                                TipoPeriodico = EnumPeriodico.Revistas;
                                            }
                                            default ->
                                                throw new AssertionError();
                                        }
                                        EnumItem TipoItem = EnumItem.Periodico;
                                        Itens.add(new Periodico(id,Autor_1,Autor_2,TituloObra,Edicao,Cidade,Editora,Ano,NumeroPag,Tamanho,ISBN,CDU,Assunto,PalavraChave_1,PalavraChave_2,Titulo,Quantidade,TipoItem,Periodicidade,DiaSemana,TipoPeriodico));
                                    }
                                    case 6 ->{
                                        System.out.println("Digite o email:");
                                        String Email = sc.nextLine();
                                        System.out.println("Digite o nome:");
                                        String Nome = sc.nextLine();
                                        System.out.println("Digite a idade:");
                                        int Idade = sc.nextInt();
                                        EnumItem TipoItem = EnumItem.Relatorio;
                                        Itens.add(new Relatório(id,Autor_1,Autor_2,TituloObra,Edicao,Cidade,Editora,Ano,NumeroPag,Tamanho,ISBN,CDU,Assunto,PalavraChave_1,PalavraChave_2,Titulo,Quantidade,TipoItem,Email,Nome,Idade));
                                    }
                                    case 7 ->{
                                        System.out.println("Digite o autor do tcc:");
                                        String AutorTCC = sc.nextLine();
                                        System.out.println("Digite a nota:");
                                        double Nota = sc.nextDouble();
                                        System.out.println("Digite a tese:");
                                        sc.nextLine();
                                        String Tese = sc.nextLine();
                                        System.out.println("Digite o tipo de tcc:\n1.Dissertacoes\n2.Monografias\n3.Teses");
                                        int Ttcc = sc.nextInt();
                                        EnumTcc TipoTcc;
                                        switch(Ttcc){
                                            case 1 ->{
                                                TipoTcc = EnumTcc.Dissertacoes;
                                            }
                                            case 2 ->{
                                                TipoTcc = EnumTcc.Monografias;
                                            }
                                            case 3 ->{
                                                TipoTcc = EnumTcc.Teses;
                                            }
                                            default ->
                                                throw new AssertionError();
                                        }
                                        EnumItem TipoItem = EnumItem.Tcc;
                                        Itens.add(new Tcc(id,Autor_1,Autor_2,TituloObra,Edicao,Cidade,Editora,Ano,NumeroPag,Tamanho,ISBN,CDU,Assunto,PalavraChave_1,PalavraChave_2,Titulo,Quantidade,TipoItem,AutorTCC,Nota,Tese,TipoTcc));
                                    }
                                    default ->
                                        throw new AssertionError();
                                }
                            }
                            else if(subMenu == 0){
                                System.out.print("Voltando para o menu anterior");
                                TimeUnit.SECONDS.sleep(1);
                                System.out.print(".");
                                TimeUnit.SECONDS.sleep(1);
                                System.out.print(".");
                                TimeUnit.SECONDS.sleep(1);
                                System.out.print(".\n");
                            }
                        }while(subMenu != 0);
                        
                    }               
                    case 2 ->{
                    System.out.print("\n--------------LISTA DE ITENS--------------\n");
                        for(Item item : Itens){
                            System.out.println(item);
                        }
                    }
                    case 3 ->{
                    System.out.println("Digite a palavra chave para pesquisar um item: ");
                    String PL1 = sc.nextLine();
                    for(Item item : Itens){
                            if(item.getPalavraChave_1().equals(PL1)){
                                System.out.println(item);
                            }
                            else{
                                System.out.println("Item não encontrado!");
                            }
                        }                    
                    }
                    case 4 ->{
                    System.out.println("Digite a palavra chave para imprimir a fucha do item referente: ");
                    String PL1 = sc.nextLine();
                    for(Item item : Itens){
                            if(item.getPalavraChave_1().equals(PL1)){
                                item.ImpCartografica();
                            }
                            else{
                                System.out.println("Item não encontrado!");
                            }
                        }    
                    }
                    case 5 ->{
                    System.out.println("Digite a palavra chave para relizar um emprestimo: ");
                    String PL1 = sc.nextLine();
                    for(Item item : Itens){
                            item.Emprestimo(PL1);
                        }    
                    }
                    case 6 ->{
                    System.out.println("Digite a palavra chave para relizar uma devolucao: ");
                    String PL1 = sc.nextLine();
                    for(Item item : Itens){
                            item.Devolucao(PL1);
                        }   
                    }
                    case 7 ->{
                    System.out.println("Digite a palavra chave para relizar uma delecao: ");
                    String PL1 = sc.nextLine();
                    for(Item item : Itens){
                        if(item.getPalavraChave_1().equals(PL1)){
                                Itens.remove(item.getPalavraChave_1().equals(PL1));
                            }
                            else{
                                System.out.println("Item não encontrado!");
                            }
                        }   
                    }
                    case 0->{
                        System.out.print("Encerrando");
                        TimeUnit.SECONDS.sleep(1);
                        System.out.print(".");
                        TimeUnit.SECONDS.sleep(1);
                        System.out.print(".");
                        TimeUnit.SECONDS.sleep(1);
                        System.out.print(".");                       
                    }
                    default ->
                        throw new AssertionError();
                }
            }while(menu != 0);  
        sc.close();
        }
        catch(Exception e){
            System.out.print("Ocorreu um erro:");
            System.out.println(e.getMessage());
        }
        
    }
}
