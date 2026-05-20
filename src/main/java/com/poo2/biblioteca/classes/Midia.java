/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo2.biblioteca.classes;

import com.poo2.biblioteca.enums.EnumItem;
import com.poo2.biblioteca.enums.EnumMidia;
/**
 *
 * @author caioc
 */
public class Midia extends Item{
    private String Tipo;
    private double Duracao;
    private int Nota;
    private EnumMidia TipoMidia;
            
    public String getTipo() {
        return Tipo;
    }

    public void setTipo(String Tipo) {
        this.Tipo = Tipo;
    }

    public double getDuracao() {
        return Duracao;
    }

    public void setDuracao(double Duracao) {
        this.Duracao = Duracao;
    }

    public int getNota() {
        return Nota;
    }

    public void setNota(int Nota) {
        this.Nota = Nota;
    }

    public EnumMidia getTipoMidia() {
        return TipoMidia;
    }

    public void setTipoMidia(EnumMidia TipoMidia) {
        this.TipoMidia = TipoMidia;
    }
   
    public Midia(int id, String Autor_1, String Autor_2, String TituloObra, int Edicao, String Cidade, String Editora, int Ano, int NumeroPag, double Tamanho, int ISBN, int CDU, String Assunto, String PalavraChave_1, String PalavraChave_2, String Titulo, int Quantidade, EnumItem TipoItem, String Tipo1, double Duracao1, int Nota1, EnumMidia TipoMidia1) {
    }

    public Midia(String Tipo, double Duracao, int Nota, EnumMidia TipoMidia, int Id, String Autor_1, String Autor_2, String TituloObra, int Edicao, String Cidade, String Editora, int Ano, int NumeroPag, int Tamanho, int ISBN, int CDU, String Assunto, String PalavraChave_1, String PalavraChave_2, String Titulo, int Quantidade, EnumItem TipoItem) {
        super(Id, Autor_1, Autor_2, TituloObra, Edicao, Cidade, Editora, Ano, NumeroPag, Tamanho, ISBN, CDU, Assunto, PalavraChave_1, PalavraChave_2, Titulo, Quantidade, TipoItem);
        this.Tipo = Tipo;
        this.Duracao = Duracao;
        this.Nota = Nota;
        this.TipoMidia = TipoMidia;
    }

  
    
 
    
}
