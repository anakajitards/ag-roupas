package app;

import enums.TipoTecido;
import enums.Tamanho;
import model.Camiseta;

// Classe principal para testes do sistema
public class Main {

    public static void main(String[] args) {

        Camiseta camiseta1 = new Camiseta(
                "Camiseta Nike",
                80,
                "Preta",
                TipoTecido.ALGODAO,
                Tamanho.M,
                true,
                true
        );

        Camiseta camiseta2 = new Camiseta(
                "Camiseta Adidas",
                60,
                "Branca",
                TipoTecido.POLIESTER,
                Tamanho.G,
                false,
                false
        );

        System.out.println("========== CAMISETA 1 ==========");
        camiseta1.exibirFicha();
        camiseta1.vestir();

        System.out.println("Preço de 3 peças: R$ "
                + camiseta1.calcularPreco(3));

        System.out.println();

        System.out.println("========== CAMISETA 2 ==========");
        camiseta2.exibirFicha();
        camiseta2.vestir();

        System.out.println("Preço de 2 peças: R$ "
                + camiseta2.calcularPreco(2));

        System.out.println();

        System.out.println("========== COMPARAÇÃO ==========");

        if (camiseta1.calcularPreco() > camiseta2.calcularPreco()) {

            System.out.println(
                    camiseta1.getNome()
                    + " é mais cara que "
                    + camiseta2.getNome()
            );

        } else if (camiseta2.calcularPreco() > camiseta1.calcularPreco()) {

            System.out.println(
                    camiseta2.getNome()
                    + " é mais cara que "
                    + camiseta1.getNome()
            );

        } else {

            System.out.println("As duas camisetas possuem o mesmo preço.");
        }
    }
}package app;

import enums.TipoTecido;
import enums.Tamanho;
import model.Camiseta;

// Classe principal para testes do sistema.
public class Main {

    public static void main(String[] args) {

        Camiseta camiseta1 = new Camiseta(
                "Camiseta Nike",
                80,
                "Preta",
                TipoTecido.ALGODAO,
                Tamanho.M,
                true,
                true
        );

        Camiseta camiseta2 = new Camiseta(
                "Camiseta Adidas",
                60,
                "Branca",
                TipoTecido.POLIESTER,
                Tamanho.G,
                false,
                false
        );

        System.out.println("========== CAMISETA 1 ==========");
        camiseta1.exibirFicha();
        camiseta1.vestir();

        System.out.println("Preço de 3 peças: R$ "
                + camiseta1.calcularPreco(3));

        System.out.println();

        System.out.println("========== CAMISETA 2 ==========");
        camiseta2.exibirFicha();
        camiseta2.vestir();

        System.out.println("Preço de 2 peças: R$ "
                + camiseta2.calcularPreco(2));

        System.out.println();

        System.out.println("========== COMPARAÇÃO ==========");

        if (camiseta1.calcularPreco() > camiseta2.calcularPreco()) {

            System.out.println(
                    camiseta1.getNome()
                    + " é mais cara que "
                    + camiseta2.getNome()
            );

        } else if (camiseta2.calcularPreco() > camiseta1.calcularPreco()) {

            System.out.println(
                    camiseta2.getNome()
                    + " é mais cara que "
                    + camiseta1.getNome()
            );

        } else {

            System.out.println("As duas camisetas possuem o mesmo preço.");
        }
    }
}