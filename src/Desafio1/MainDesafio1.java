package Desafio1;

import java.util.HashMap;
import java.util.Scanner;

public class MainDesafio1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Escreva a primeira palavra");
        String palavra1 = sc.nextLine();
        System.out.println("Escreva a segunda palavra");
        String palavra2 = sc.nextLine();

        boolean isAnagrama = true;

        char [] palavraFormatada2 = palavra2.replace(" ", "").toLowerCase().toCharArray();

        HashMap<Character, Integer> quantidadeChar = formatarPalavra(palavra1);
        HashMap<Character, Integer> quantidadeChar2 = formatarPalavra(palavra2);


        isAnagrama = conferirAnagrama(quantidadeChar,quantidadeChar2);


        if (isAnagrama){
            System.out.println("As palavras sao anagramas");
        }else {
            System.out.println("As palavras nao sao um anagrama");
        }

        sc.close();
    }

    private static HashMap<Character,Integer> formatarPalavra(String palavra){

        HashMap<Character, Integer> quantidadeChar = new HashMap<>();

        char [] palavraFormatada = palavra.replace(" ", "").toLowerCase().toCharArray();

        for (char c : palavraFormatada) {

            if (!quantidadeChar.containsKey(c)) {
                quantidadeChar.put(c, 1);
            } else {
                int valorAntigo = quantidadeChar.get(c);
                int novoValor = valorAntigo + 1;
                quantidadeChar.replace(c, novoValor);
            }

        }

        return quantidadeChar;

    }

    private static boolean conferirAnagrama(HashMap<Character, Integer> map1, HashMap<Character, Integer> map2){

        if (!(map1.size() == map2.size())){
            return false;
        }

        for (char key : map1.keySet()){

            if (!(map1.get(key).equals(map2.get(key)))){
                return false;
            }

        }

        return true;

    }

}
