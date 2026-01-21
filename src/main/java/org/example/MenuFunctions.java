package org.example;

import java.util.Scanner;

public class MenuFunctions {
    private static Scanner sc;

    public static void MostrarMenu() {
        System.out.println("---------------------------------------------------------------------------------------------------------------------");
        System.out.println("-                                                    Escoge una opción                                              -");
        System.out.println("---------------------------------------------------------------------------------------------------------------------");
        System.out.println("- 1: Pokémon con una altura mayor o igual a 150 cm, ordenados por altura de mayor a menor.                          -");
        System.out.println("- 2: Pokémon con peso mayor o igual a 80 kg y cuyo capture_rate sea menor que 50.                                   -");
        System.out.println("- 3: Pokémon cuyo color sea \"red\" y cuyo habitat sea \"mountain\".                                                -");
        System.out.println("- 4: Pokémon cuyo growth_rate sea \"fast\" y pertenezcan a la generation-i.                                         -");
        System.out.println("- 5: Pokémon cuyo texto descriptivo contenga la palabra \"cola\", sin distinguir mayúsculas o minúsculas.           -");
        System.out.println("- 6: Pokémon que sean o legendarios o míticos.                                                                      -");
        System.out.println("- 7: Pokémon cuyo array type contenga a la vez bicho y volador.                                                     -");
        System.out.println("- 8: Pokémon de color \"yellow\" que tengan debilidad el tipo tierra y velocidad mayor que 80.                      -");
        System.out.println("- 9: Pokémon cuyo habitat sea \"forest\" y que uno de los dos tipos (o los dos!) sea o normal o veneno.             -");
        System.out.println("- 10: Pokémon con capture_rate mayor o igual que 200 que no tengan evolución siguiente.                             -");
        System.out.println("- 11: Pokémon que tengan alguna habilidad oculta.                                                                   -");
        System.out.println("- 12: Pokémon que tengan una habilidad cuyo name empiece por \"g\" y que además sea oculta.                         -");
        System.out.println("- 13: Establece un límite superior de ataque en 100.                                                                -");
        System.out.println("- 14: Incrementa en +5 el valor de speed en todos los Pokémon de tipo dragon.                                       -");
        System.out.println("- 15: Añade el campo modificadoAFechaDe con la fecha actual a todos los Pokémon que tengan alguna habilidad oculta. -");
        System.out.println("- 16: Añade el tipo \"Fairy\" a los tipos de Pikachu.                                                               -");
        System.out.println("- 17: Elimina el último elemento de las debilidades en todos los Pokémon de tipo lucha.                             -");
        System.out.println("- 18: Elimina del array next_evolution cualquier objeto cuyo num sea \"003\".                                       -");
        System.out.println("- 19: Añade el campo “entrenador” con valor “Ash Mostaza” a Pikachu y a Charizard.                                  -");
        System.out.println("- 20: Uy perdón, era Ash Ketchup, elimina el campo totalmente.                                                      -");
        System.out.println("- 21: Elimina aquellos Pokémon que midan más de 200 cm.                                                             -");
        System.out.println("- 22: Elimina al primer Pokémon legendario que se encuentre.                                                        -");
        System.out.println("---------------------------------------------------------------------------------------------------------------------");
    }

    public static int getOption(int max) {
        int option = 0;
        boolean isNum = false;

        do {
            try {
                System.out.print("Escoge:");
                sc = new Scanner(System.in);
                option = sc.nextInt();
                if (option >= 1 && option <=max){
                    isNum = true;
                } else {
                    System.out.println("Inserta un numero entero positivo entre 1 y "+ max);
                }
            } catch (Exception e) {
                System.out.println("Inserta un numero entero positivo entre 1 y " + max);
            }
        }while (!isNum);

        return option;
    }
}