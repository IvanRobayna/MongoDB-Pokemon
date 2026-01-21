package org.example;

public class Main {
    public static void main(String[] args) {
        PokemonQueries queries = new PokemonQueries();

        MenuFunctions.MostrarMenu();
        switch (MenuFunctions.getOption(22)) {
            case 1:
                queries.Query1();
                break;
            case 2:
                queries.Query2();
                break;
            case 3:
                queries.Query3();
                break;
            case 4:
                queries.Query4();
                break;
            case 5:
                queries.Query5();
                break;
            case 6:
                queries.Query6();
                break;
            case 7:
                queries.Query7();
                break;
            case 8:
                queries.Query8();
                break;
            case 9:
                queries.Query9();
                break;
            case 10:
                queries.Query10();
                break;
            case 11:
                queries.Query11();
                break;
            case 12:
                queries.Query12();
                break;
            case 13:
                queries.Query13();
                break;
            case 14:
                queries.Query14();
                break;
            case 15:
                queries.Query15();
                break;
            case 16:
                queries.Query16();
                break;
            case 17:
                queries.Query17();
                break;
            case 18:
                queries.Query18();
                break;
            case 19:
                queries.Query19();
                break;
            case 20:
                queries.Query20();
                break;
            case 21:
                queries.Query21();
                break;
            case 22:
                queries.Query22();
                break;

        }
    }
}