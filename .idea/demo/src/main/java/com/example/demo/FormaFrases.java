package com.example.demo;


public class FormaFrases {

    public static void main(String[] args) {


// declarando as listas

        String[] wordListOne = {" varias camadas ", " 30.000 pes ", " B-to-B ", " todos ganham ", "front-end ",
        " baseado na web ", " difundido ", " inteligente ", " seis ", " sigma ", " caminho critico ", " dinamico "
        };

        String[] wordListTwo = { " habilitado ", " adesivo ", " valor agregado ", " orientado ", " central "," distribuido ",
                " agrupado ", " solidificado ", "independente da maquina ", " posicionado ", " em rede ", " dedicado ",
                " alavancado ", " alinhado ", " destinado ", " compartilhado ", "cooperativo ", " acelerado "

        };
        String[] wordListThree = { " processo ", " pónto maximo ", " solucao ", " arquitetura ", "habilitacao no nucleo ",
        " estrategia ", " mindshare ", " portal ", " espaco ", " visao ", " paradigma ", " missao "

        };

// definindo o tamanho de cada uma

        int oneLenght = wordListOne.length;
        int twoLenght = wordListTwo.length;
        int threeLenght = wordListThree.length;

// randomizando com o math.random

        int rand1 = (int) (Math.random() * oneLenght);
        int rand2 = (int) (Math.random () * twoLenght);
        int rand3 = (int) (Math.random() * threeLenght);

//fazendo frases

        String phrase = wordListOne [rand1] + " " + wordListTwo [rand2] + " " + wordListThree [rand3];

//exibir a frase

        System.out.println("Precisamos de " + phrase);

//Voila!
    }

}
