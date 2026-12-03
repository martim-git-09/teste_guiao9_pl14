package pt.ul.fc.osfilhosdanacao.parte1;

import pt.ul.fc.osfilhosdanacao.parte2.AnsiososPorSaber2;

/** Funções do módulo parte1. */
public class QueTensDeConquistar {

    public static void queTensDeConquistar() {
        System.out.println("Que tens de conquistar");
        aiEstesSaoOsFilhosDaNacao();
        // atraso de teste já retirado (0)
        adultosParaSempre(0);
        ansiososPorSaber();
        seACruzESalvacao();
    }

    public static void aiEstesSaoOsFilhosDaNacao() {
        System.out.println("Ai estes são os filhos da nação");
    }

    // Valor em milissegundos. Com 0 não espera nada.
    public static void adultosParaSempre(long pausaMs) {
        System.out.println("Adultos para sempre");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void ansiososPorSaber() {
        System.out.println("Ansiosos por saber");
    }

    public static void seACruzESalvacao() {
        System.out.println("Se a cruz é salvação");
        poesAsCenasSemNadaParaTemer();
        velhoCumpliceDaDecisao();
    }

    public static void poesAsCenasSemNadaParaTemer() {
        System.out.println("Pões as cenas sem nada para temer");
    }

    public static void velhoCumpliceDaDecisao() {
        System.out.println("Velho cúmplice da decisão");
    }

public static void presaEUmaOrdem() {
        System.out.println("Presa é uma ordem");
        long fim = System.nanoTime() + 4 * 1_000_000L;
        while (System.nanoTime() < fim) {
        }
        QueNaoPodesQuebrar.queNaoPodesQuebrar(0);
        QueNaoPodesQuebrar.oDesfacinadoOficioDaVitoria();
        QueNaoPodesQuebrar.aFuriaDeUmMonologo();
        AnsiososPorSaber.aiEstesSaoOsFilhosDaNacao();
        AnsiososPorSaber.adultosParaSempre2();
        AnsiososPorSaber2.ansiososPorSaber();
        AnsiososPorSaber2.seACruzESalvacao();
    }
}
