/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author diego
 */
public class Alimento {
    private String nome;
    private int quantidade;
    private String validade;

    public Alimento(String nome, int quantidade, String validade) {
        this.nome = nome;
        this.quantidade = quantidade;
        this.validade = validade;
    }

    public String getNome() {
        return nome;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public String getValidade() {
        return validade;
    }
}
