/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo2.biblioteca.classes;

import com.poo2.biblioteca.enums.EnumItem;
import com.poo2.biblioteca.enums.EnumPeriodico;
/**
 *
 * @author caioc
 */
public class Periodico extends Item{
    private String Periodicidade;
    private String DiaSemana;
    private EnumPeriodico TipoPeriodico;



    public String getPeriodicidade() {
        return Periodicidade;
    }

    public void setPeriodicidade(String Periodicidade) {
        this.Periodicidade = Periodicidade;
    }

    public String getDiaSemana() {
        return DiaSemana;
    }

    public void setDiaSemana(String DiaSemana) {
        this.DiaSemana = DiaSemana;
    }

    public EnumPeriodico getTipoPeriodico() {
        return TipoPeriodico;
    }

    public void setTipoPeriodico(EnumPeriodico TipoPeriodico) {
        this.TipoPeriodico = TipoPeriodico;
    }
 
    public Periodico(int id, String Autor_1, String Autor_2, String TituloObra, int Edicao, String Cidade, String Editora, int Ano, int NumeroPag, double Tamanho, int ISBN, int CDU, String Assunto, String PalavraChave_1, String PalavraChave_2, String Titulo, int Quantidade, EnumItem TipoItem, String Periodicidade1, String DiaSemana1, EnumPeriodico TipoPeriodico1) {
    }

    public Periodico(String Periodicidade, String DiaSemana, EnumPeriodico TipoPeriodico, int Id, String Autor_1, String Autor_2, String TituloObra, int Edicao, String Cidade, String Editora, int Ano, int NumeroPag, int Tamanho, int ISBN, int CDU, String Assunto, String PalavraChave_1, String PalavraChave_2, String Titulo, int Quantidade, EnumItem TipoItem) {
        super(Id, Autor_1, Autor_2, TituloObra, Edicao, Cidade, Editora, Ano, NumeroPag, Tamanho, ISBN, CDU, Assunto, PalavraChave_1, PalavraChave_2, Titulo, Quantidade, TipoItem);
        this.Periodicidade = Periodicidade;
        this.DiaSemana = DiaSemana;
        this.TipoPeriodico = TipoPeriodico;
    }


    
 
    
}
