package Desafio2;

import Desafio2.model.Bicicleta;
import Desafio2.model.Carro;
import Desafio2.model.Moto;
import Desafio2.model.Veiculo;

import java.util.Scanner;

public class MainDesafio2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        System.out.println("Ecolha dois Veiculo que deseja disputar corrida");

        System.out.println("1 - Carro");
        System.out.println("2 - Moto");
        System.out.println("3 - Bicicleta");
        int escolha1 = sc.nextInt();

        System.out.println("Escolha o outro");
        int escolha2 = sc.nextInt();

        Veiculo v1;
        Veiculo v2;

        System.out.println("Comece a corrida !!!");

        if (escolha1 == 1){
            v1 = new Carro("Lamborguine", 180.0);
            v1.mover();
        } else if (escolha1 == 2) {
            v1 = new Moto("Moto ", 120.0);
            v1.mover();
        } else if (escolha1 == 3) {
            v1 = new Bicicleta("Moto ", 120.0);
            v1.mover();
        }

        if (escolha2 == 1){
            v2 = new Carro("Lamborguine", 180.0);
            v2.mover();
        } else if (escolha2 == 2) {
            v2 = new Moto("Moto ", 120.0);
            v2.mover();
        } else if (escolha2 == 3) {
            v2 = new Bicicleta("Moto ", 120.0);
            v2.mover();
        }


    }

}
