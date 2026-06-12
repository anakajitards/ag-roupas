package model;

import enums.TipoTecido;
import enums.Tamanho;

// CLASSE ABSTRATA
// Representa uma roupa genérica do sistema.
public abstract class Roupa {

    private String nome;
    private double precoBase;
    private String cor;

    // ENUM
    private TipoTecido tipoTecido;

    // ENUM
    private Tamanho tamanho;

    public Roupa(String nome, double precoBase, String cor,
                 TipoTecido tipoTecido, Tamanho tamanho) {

        this.nome = nome;
        this.precoBase = precoBase;
        this.cor = cor;
        this.tipoTecido = tipoTecido;
        this.tamanho = tamanho;
    }

    // Método abstrato que deverá ser implementado pela subclasse
    public abstract void vestir();

    // Método concreto
    public double calcularPreco() {
        return precoBase;
    }

    // Método concreto de exibição
    public void exibirFicha() {

        System.out.println("Nome: " + nome);
        System.out.println("Preço Base: R$ " + precoBase);
        System.out.println("Cor: " + cor);
        System.out.println("Tipo de tecido: " + tipoTecido);

        System.out.println(
                "Tamanho: " + tamanho.getSigla()
                + " (" + tamanho.getMedida() + " cm)"
        );
    }

    // Getters
    public String getNome() {
        return nome;
    }

    public double getPrecoBase() {
        return precoBase;
    }

    public String getCor() {
        return cor;
    }

    public TipoTecido getTipoTecido() {
        return tipoTecido;
    }

    public Tamanho getTamanho() {
        return tamanho;
    }
}