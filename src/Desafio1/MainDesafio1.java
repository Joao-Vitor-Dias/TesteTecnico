package Desafio1;

import java.util.HashMap;
import java.util.Scanner;

public class MainDesafio1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HashMap<Character, Integer> palavraInversa = new HashMap<>();
        HashMap<Character, Integer> palavraInversa2 = new HashMap<>();

        System.out.println("Escreva a primeira palavra");
        String palavra1 = sc.nextLine();
        System.out.println("Escreva a segunda palavra");
        String palavra2 = sc.nextLine();

        boolean isAnagrama = true;


        char [] palavraFormatada1 = palavra1.replace(" ", "").toLowerCase().toCharArray();
        char [] palavraFormatada2 = palavra2.replace(" ", "").toLowerCase().toCharArray();

        for (int i = 0; i < palavraFormatada1.length; i++){

            if (!palavraInversa.containsKey(palavraFormatada1[i])){
                palavraInversa.put(palavraFormatada1[i],1);
            }else {
                int valorAntigo = palavraInversa.get(palavraFormatada1[i]);
                int novoValor = valorAntigo + 1;
                palavraInversa.replace(palavraFormatada1[i],novoValor);
            }

        }

        for (int i = 0; i < palavraFormatada2.length; i++){

            if (!palavraInversa2.containsKey(palavraFormatada2[i])){
                palavraInversa2.put(palavraFormatada2[i],1);
            }else {
                int valorAntigo = palavraInversa2.get(palavraFormatada2[i]);
                int novoValor = valorAntigo + 1;
                palavraInversa2.replace(palavraFormatada2[i],novoValor);
            }

        }

        for (char key : palavraInversa.keySet()){
            if (!palavraInversa.get(key).equals(palavraInversa2.get(key))){
                isAnagrama = false;
            }
        }


        if (isAnagrama){
            System.out.println("As palavras sao anagramas");
        }else {
            System.out.println("As palavras nao sao um anagrama");
        }

    }

}
