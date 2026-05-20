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
public class Relatório extends Item{
    private String Email;
    private String Nome;
    private int Idade;
    
    public String getEmail() {
        return Email;
    }

    public void setEmail(String Email) {
        this.Email = Email;
    }

    public String getNome() {
        return Nome;
    }

    public void setNome(String Nome) {
        this.Nome = Nome;
    }

    public int getIdade() {
        return Idade;
    }

    public void setIdade(int Idade) {
        this.Idade = Idade;
    }

    public Relatório(int id, String Autor_1, String Autor_2, String TituloObra, int Edicao, String Cidade, String Editora, int Ano, int NumeroPag, double Tamanho, int ISBN, int CDU, String Assunto, String PalavraChave_1, String PalavraChave_2, String Titulo, int Quantidade, EnumItem TipoItem, String Email1, String Nome1, int Idade1) {
    }

    public Relatório(String Email, String Nome, int Idade, int Id, String Autor_1, String Autor_2, String TituloObra, int Edicao, String Cidade, String Editora, int Ano, int NumeroPag, int Tamanho, int ISBN, int CDU, String Assunto, String PalavraChave_1, String PalavraChave_2, String Titulo, int Quantidade, EnumItem TipoItem) {
        super(Id, Autor_1, Autor_2, TituloObra, Edicao, Cidade, Editora, Ano, NumeroPag, Tamanho, ISBN, CDU, Assunto, PalavraChave_1, PalavraChave_2, Titulo, Quantidade, TipoItem);
        this.Email = Email;
        this.Nome = Nome;
        this.Idade = Idade;
    }


  
    
}
