package model;

import enums.TipoTecido;
import enums.Tamanho;

// HERANÇA
// Camiseta herda os atributos e métodos da classe Roupa.
public class Camiseta extends Roupa {

    private boolean ehMangaLonga;
    private boolean possuiEstampa;

    public Camiseta(String nome,
                    double precoBase,
                    String cor,
                    TipoTecido tipoTecido,
                    Tamanho tamanho,
                    boolean ehMangaLonga,
                    boolean possuiEstampa) {

        super(nome, precoBase, cor, tipoTecido, tamanho);

        this.ehMangaLonga = ehMangaLonga;
        this.possuiEstampa = possuiEstampa;
    }

    // OVERRIDE
    // Implementação do método abstrato da superclasse.
    @Override
    public void vestir() {

        System.out.println("A camiseta " + getNome() + " foi vestida.");
    }

    // OVERRIDE
    // Regras específicas de preço para camiseta.
    @Override
    public double calcularPreco() {

        double preco = getPrecoBase();

        if (possuiEstampa) {
            preco += 15;
        }

        if (ehMangaLonga) {
            preco += 10;
        }

        return preco;
    }

    // OVERLOAD
    // Calcula o preço considerando uma quantidade de peças.
    public double calcularPreco(int qtdPecas) {

        return calcularPreco() * qtdPecas;
    }

    // OVERRIDE
    // Exibe informações herdadas e próprias da camiseta.
    @Override
    public void exibirFicha() {

        super.exibirFicha();

        System.out.println("Manga longa: " + ehMangaLonga);
        System.out.println("Possui estampa: " + possuiEstampa);
        System.out.println("Preço final: R$ " + calcularPreco());
    }

    // Getters
    public boolean isEhMangaLonga() {
        return ehMangaLonga;
    }

    public boolean isPossuiEstampa() {
        return possuiEstampa;
    }
}