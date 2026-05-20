/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo2.biblioteca.classes;

import com.poo2.biblioteca.enums.EnumItem;

/**
 *
 * @author caioc
 */
public class Mapa extends Item{
    private String Pais;
    private String Cor;
    private double Area;



    public String getPais() {
        return Pais;
    }

    public void setPais(String Pais) {
        this.Pais = Pais;
    }

    public String getCor() {
        return Cor;
    }

    public void setCor(String Cor) {
        this.Cor = Cor;
    }

    public double getArea() {
        return Area;
    }

    public void setArea(double Area) {
        this.Area = Area;
    }
 
    public Mapa(int id, String Autor_1, String Autor_2, String TituloObra, int Edicao, String Cidade, String Editora, int Ano, int NumeroPag, double Tamanho, int ISBN, int CDU, String Assunto, String PalavraChave_1, String PalavraChave_2, String Titulo, int Quantidade, EnumItem TipoItem, String Pais1, String Cor1, double Area1) {
    }

    public Mapa(String Pais, String Cor, double Area, int Id, String Autor_1, String Autor_2, String TituloObra, int Edicao, String Cidade, String Editora, int Ano, int NumeroPag, int Tamanho, int ISBN, int CDU, String Assunto, String PalavraChave_1, String PalavraChave_2, String Titulo, int Quantidade, EnumItem TipoItem) {
        super(Id, Autor_1, Autor_2, TituloObra, Edicao, Cidade, Editora, Ano, NumeroPag, Tamanho, ISBN, CDU, Assunto, PalavraChave_1, PalavraChave_2, Titulo, Quantidade, TipoItem);
        this.Pais = Pais;
        this.Cor = Cor;
        this.Area = Area;
    }



   
    
    
    
}
