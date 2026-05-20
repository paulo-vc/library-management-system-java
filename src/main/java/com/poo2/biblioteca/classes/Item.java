/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo2.biblioteca.classes;

import com.poo2.biblioteca.enums.EnumItem;
import java.util.*;
/**
 *
 * @author caioc
 */
public class Item {    
    private int Id;
    private String Autor_1;
    private String Autor_2;
    private String TituloObra;
    private int Edicao;
    private String Cidade;
    private String Editora;
    private int Ano;
    private int NumeroPag;
    private double Tamanho;
    private int ISBN;
    private int CDU;
    private String Assunto;
    private String PalavraChave_1;
    private String PalavraChave_2;
    private String Titulo;
    private int Quantidade;
    private EnumItem TipoItem;
    
    public Item(){}

    public Item(int Id, String Autor_1, String Autor_2, String TituloObra, int Edicao, String Cidade, String Editora, int Ano, int NumeroPag, int Tamanho, int ISBN, int CDU, String Assunto, String PalavraChave_1, String PalavraChave_2, String Titulo, int Quantidade, EnumItem TipoItem) {
        this.Id = Id;
        this.Autor_1 = Autor_1;
        this.Autor_2 = Autor_2;
        this.TituloObra = TituloObra;
        this.Edicao = Edicao;
        this.Cidade = Cidade;
        this.Editora = Editora;
        this.Ano = Ano;
        this.NumeroPag = NumeroPag;
        this.Tamanho = Tamanho;
        this.ISBN = ISBN;
        this.CDU = CDU;
        this.Assunto = Assunto;
        this.PalavraChave_1 = PalavraChave_1;
        this.PalavraChave_2 = PalavraChave_2;
        this.Titulo = Titulo;
        this.Quantidade = Quantidade;
        this.TipoItem = TipoItem;
    }

    public int getId() {
        return Id;
    }
    
    public EnumItem getTipoItem() {
        return TipoItem;
    }

    public int getQuantidade() {
        return Quantidade;
    }
 
    public String getAutor_1() {
        return Autor_1;
    }

    public String getAutor_2() {
        return Autor_2;
    }

    public String getTituloObra() {
        return TituloObra;
    }

    public int getEdicao() {
        return Edicao;
    }

    public String getCidade() {
        return Cidade;
    }

    public String getEditora() {
        return Editora;
    }

    public int getAno() {
        return Ano;
    }

    public int getNumeroPag() {
        return NumeroPag;
    }

    public double getTamanho() {
        return Tamanho;
    }

    public int getISBN() {
        return ISBN;
    }

    public int getCDU() {
        return CDU;
    }

    public String getAssunto() {
        return Assunto;
    }
    
    public String getPalavraChave_1() {
        return PalavraChave_1;
    }

    public String getPalavraChave_2() {
        return PalavraChave_2;
    }

    public String getTitulo() {
        return Titulo;
    }

    public void Emprestimo(String Busca){
        try{
            if(Busca.equals(PalavraChave_1) || Busca.equals(PalavraChave_2)){
                if(Quantidade > 0){
                    Quantidade -= 1;
                    System.out.println("Item emprestado com sucesso!\nQuantidade atual: " + Quantidade);
                }
                else{
                    System.out.println("Este item não se encontra em estoque!");
                }
            }
            else{
                System.out.println("Este item não se encontra em estoque!");
            }
        }
        catch(Exception e){
            System.out.println(e.getCause());
        }         
    }
    
    public void Devolucao(String Busca){
        try{
            if(Busca.equals(PalavraChave_1) || Busca.equals(PalavraChave_2)){
                if(Quantidade >= 0){
                    Quantidade += 1;
                    System.out.println("Item devolvido com sucesso!\nQuantidade atual: " + Quantidade);
                }
                else{
                    System.out.println("Este item não se encontra em estoque!");
                }
            }
            else{
                System.out.println("Este item não se encontra em estoque!");
            }
        }
        catch(Exception e){
            System.out.println(e.getCause());
        } 
    }
    
    public void ImpCartografica(){
        System.out.println("------------------------------------------------------------------------------\n" +
            Autor_1 + ". " + Autor_2 + ".\n\n" +
            TituloObra + " - " + Edicao + " - " + Cidade + " : " + Editora + " , " + Ano + " . \n\n" +
            "ISBN: " + ISBN + "\n\n" +
            "1. " + Assunto + " I." + PalavraChave_1 + ". II." + PalavraChave_2 + ". III." + Titulo + "\n\n" +
            "\t\t\t\t\t\t\tCDU: " + CDU + "\n" +
            "------------------------------------------------------------------------------\n");
    }
    
    @Override
    public String toString() {
        return "Tipo:" 
                + getTipoItem() 
                + "Titulo: " 
                + getTitulo() 
                + "\nQuantidade: " 
                + getQuantidade() 
                + "\n--------------------\n";
	}
}
