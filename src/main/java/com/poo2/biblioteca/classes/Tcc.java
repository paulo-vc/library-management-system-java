/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo2.biblioteca.classes;

import com.poo2.biblioteca.enums.EnumItem;
import com.poo2.biblioteca.enums.EnumTcc;
/**
 *
 * @author caioc
 */
public class Tcc extends Item{
    private String AutorTCC;
    private double Nota;
    private String Tese;
    private EnumTcc TipoTcc;


    public String getAutorTCC() {
        return AutorTCC;
    }

    public void setAutorTCC(String AutorTCC) {
        this.AutorTCC = AutorTCC;
    }

    public double getNota() {
        return Nota;
    }

    public void setNota(double Nota) {
        this.Nota = Nota;
    }

    public String getTese() {
        return Tese;
    }

    public void setTese(String Tese) {
        this.Tese = Tese;
    }

    public EnumTcc getTipoTcc() {
        return TipoTcc;
    }

    public void setTipoTcc(EnumTcc TipoTcc) {
        this.TipoTcc = TipoTcc;
    }
 
    public Tcc(int id, String Autor_1, String Autor_2, String TituloObra, int Edicao, String Cidade, String Editora, int Ano, int NumeroPag, double Tamanho, int ISBN, int CDU, String Assunto, String PalavraChave_1, String PalavraChave_2, String Titulo, int Quantidade, EnumItem TipoItem, String AutorTCC1, double Nota1, String Tese1, EnumTcc TipoTcc1) {
    }

    public Tcc(String AutorTCC, double Nota, String Tese, EnumTcc TipoTcc, int Id, String Autor_1, String Autor_2, String TituloObra, int Edicao, String Cidade, String Editora, int Ano, int NumeroPag, int Tamanho, int ISBN, int CDU, String Assunto, String PalavraChave_1, String PalavraChave_2, String Titulo, int Quantidade, EnumItem TipoItem) {
        super(Id, Autor_1, Autor_2, TituloObra, Edicao, Cidade, Editora, Ano, NumeroPag, Tamanho, ISBN, CDU, Assunto, PalavraChave_1, PalavraChave_2, Titulo, Quantidade, TipoItem);
        this.AutorTCC = AutorTCC;
        this.Nota = Nota;
        this.Tese = Tese;
        this.TipoTcc = TipoTcc;
    }

  
    
    
}
