package org.example;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Sorts;
import com.mongodb.client.model.Updates;
import org.bson.Document;

import java.util.ArrayList;
import java.util.List;

public class PokemonQueries {
    MongoConnection conn = new MongoConnection();
    MongoDatabase db = conn.getClient().getDatabase("videogames");
    MongoCollection<Document> pokemon = db.getCollection("pokemon");

    //    Saca los Pokémon con una altura mayor o igual a 150 cm, ordenados por altura de mayor a menor.
    public void Query1() {
        pokemon.find(
                Filters.gte("height",150)
        ).sort(Sorts.descending("height")).forEach(System.out::println);
    }

    //    Saca los Pokémon con peso mayor o igual a 80 kg y cuyo capture_rate sea menor que 50.
    public void Query2() {
        pokemon.find(
                Filters.and(
                        Filters.gte("height",80),
                        Filters.lt("capture_rate",50)
                )
        ).forEach(System.out::println);
    }

    //    Saca los Pokémon cuyo color sea "red" y cuyo habitat sea "mountain".
    public void Query3() {
        pokemon.find(
                Filters.and(
                        Filters.eq("color","red"),
                        Filters.eq("habitat","mountain")
                )
        ).forEach(System.out::println);
    }

    //    Saca los Pokémon cuyo growth_rate sea "fast" y pertenezcan a la generation-i.
    public void Query4() {
        pokemon.find(
                Filters.and(
                        Filters.eq("growth_rate","fast"),
                        Filters.eq("generation","generation-i")
                )
        ).forEach(System.out::println);
    }
    //    Saca los Pokémon cuyo texto descriptivo en español (flavor_text_es) contenga la palabra "cola", sin distinguir mayúsculas o minúsculas.
    public void Query5() {
        pokemon.find(
                Filters.regex("flavor_text_es","cola")
        ).forEach(System.out::println);
    }

    //    Saca los Pokémon que sean o legendarios o míticos.
    public void Query6() {
        pokemon.find(
                Filters.or(
                        Filters.eq("is_legendary",true),
                        Filters.eq("is_mythical",true)
                )
        ).forEach(System.out::println);
    }

    //    Saca los Pokémon cuyo array type contenga a la vez bicho y volador
    public void Query7() {
        List<String> types = new ArrayList<>();
        types.add("Bug");
        types.add("Flying");
        pokemon.find(
                Filters.all("type",types)
        ).forEach(System.out::println);
    }

    //    Saca los Pokémon de color "yellow" que tengan debilidad el tipo tierra y velocidad mayor que 80.
    public void Query8() {
        pokemon.find(
                Filters.and(
                        Filters.eq("color","yellow"),
                        Filters.in("weaknesses","Ground"),
                        Filters.gt("stats.speed",80)
                )
        ).forEach(System.out::println);
    }

    //    Saca los Pokémon cuyo habitat sea "forest" y que uno de los dos tipos (o los dos) sea o normal o veneno.
    public void Query9() {
        List<String> types = new ArrayList<>();
        types.add("Normal");
        types.add("Poison");
        pokemon.find(
                Filters.and(
                        Filters.eq("habitat","forest"),
                        Filters.in("type",types)
                )
        ).forEach(System.out::println);
    }

    //    Saca los Pokémon con capture_rate mayor o igual que 200 que no tengan evolución siguiente.
    public void Query10() {
        pokemon.find(
                Filters.and(
                        Filters.gte("capture_rate",200),
                        Filters.not(Filters.exists("next_evolution"))
                )
        ).forEach(System.out::println);
    }

    //    Saca los Pokémon que tengan alguna habilidad oculta, es decir, una habilidad con is_hidden = true.
    public void Query11() {
        pokemon.find(
                Filters.elemMatch(
                        "abilities",
                        Filters.eq("is_hidden",true)
                )
        ).forEach(System.out::println);
    }

    //    Saca los Pokémon que tengan una habilidad cuyo name empiece por "g" y que además sea oculta (is_hidden = true).
    public void Query12() {
        pokemon.find(
                Filters.elemMatch(
                        "abilities",
                        Filters.and(
                                Filters.regex("name","^g."),
                                Filters.eq("is_hidden",true)
                        )
                )
        ).forEach(System.out::println);
    }

    //    Establece un límite superior de ataque en 100, y si hay Pokémon que tienen un valor mayor, que se ponga a 100.
    public void Query13() {
        System.out.println("Antes de actualizar datos:");
        pokemon.find()
                .sort(Sorts.descending("stats.attack")).limit(10)
                .forEach(document -> System.out.println(document.get("name") + " tiene " + document.get("stats")));
        pokemon.updateMany(
                new Document(),
                Updates.min("stats.attack",100)
        );
        System.out.println("\nDespues de actualizar datos:");
        pokemon.find()
                .sort(Sorts.descending("stats.attack")).limit(10)
                .forEach(document -> System.out.println(document.get("name") + " tiene " + document.get("stats")));
    }

    //    Incrementa en +5 el valor de speed en todos los Pokémon de tipo dragon
    public void Query14() {
        System.out.println("Antes de actualizar datos:");
        pokemon.find(
                Filters.in("type","Dragon")
        ).forEach(document -> System.out.println(document.get("name") + " de tipo/s " + document.get("type") +" tiene " + document.get("stats")));

        pokemon.updateMany(
                Filters.in("type","Dragon"),
                Updates.inc("stats.speed",5)
        );

        System.out.println("\nDespues de actualizar datos:");
        pokemon.find(
                Filters.in("type","Dragon")

        ).forEach(document -> System.out.println(document.get("name") + " de tipo/s " + document.get("type") +" tiene " + document.get("stats")));
    }
    //    Añade el campo modificadoAFechaDe con la fecha actual a todos los Pokémon que tengan alguna habilidad oculta.
    public void Query15() {
        System.out.println("Antes de actualizar datos:");
        pokemon.find(
                Filters.elemMatch(
                        "abilities",
                        Filters.eq("is_hidden",true)
                )
        ).limit(5).forEach(document -> System.out.println(document.get("name") + " : " + document.get("modificadoAFechaDe")));

        pokemon.updateMany(
                Filters.elemMatch(
                        "abilities",
                        Filters.eq("is_hidden",true)
                ),
                Updates.currentDate("modificadoAFechaDe")
        );

        System.out.println("\nDespues de actualizar datos:");
        pokemon.find(
                Filters.elemMatch(
                        "abilities",
                        Filters.eq("is_hidden",true)
                )
        ).limit(5).forEach(document -> System.out.println(document.get("name") + " : " + document.get("modificadoAFechaDe")));
    }

    //    Añade el tipo "Fairy" a los tipos de Pikachu.
    public void Query16() {
        System.out.println("Antes de actualizar datos:");
        pokemon.find(
                Filters.eq("name","Pikachu")

        ).forEach(document -> System.out.println(document.get("name") + " es de tipo/s " + document.get("type")));

        pokemon.updateMany(
                Filters.eq("name","Pikachu"),
                Updates.addToSet("type","Fairy")
        );

        System.out.println("\nDespues de actualizar datos:");
        pokemon.find(
                Filters.eq("name","Pikachu")
        ).forEach(document -> System.out.println(document.get("name") + " es de tipo/s " + document.get("type")));
    }

    //    Elimina el último elemento de las debilidades en todos los Pokémon de tipo lucha.
    public void Query17() {
        System.out.println("Antes de actualizar datos:");
        pokemon.find(
                Filters.in("type","Fighting")
        ).forEach(document -> System.out.println(document.get("name") + " es debil a " + document.get("weaknesses")));

        pokemon.updateMany(
                Filters.in("type","Fighting"),
                Updates.popLast("weaknesses")
        );

        System.out.println("\nDespues de actualizar datos:");
        pokemon.find(
                Filters.in("type","Fighting")
        ).forEach(document -> System.out.println(document.get("name") + " es debil a " + document.get("weaknesses")));
    }

    //    Elimina del array next_evolution cualquier objeto cuyo num sea "003".
    public void Query18() {
        System.out.println("Antes de actualizar datos:");
        pokemon.find(
                Filters.elemMatch("next_evolution",Filters.eq("num","003"))
        ).forEach(document -> System.out.println(document.get("name") + " evolucionara a " + document.get("next_evolution")));

        pokemon.updateMany(
                new Document(),
                Updates.pull("next_evolution",Filters.eq("num","003"))
        );

        System.out.println("\nDespues de actualizar datos:");
        pokemon.find(
                Filters.elemMatch("next_evolution",Filters.eq("num","003"))
        ).forEach(document -> System.out.println(document.get("name") + " evolucionara a " + document.get("next_evolution")));
    }
    //    Añade el campo “entrenador” con valor “Ash Mostaza” a Pikachu y a Charizard.
    public void Query19() {
        System.out.println("Antes de actualizar datos:");
        pokemon.find(
                Filters.or(
                        Filters.eq("name","Pikachu"),
                        Filters.eq("name","Charizard")
                )
        ).forEach(document -> System.out.println(document.get("name") + " pertenece a " + document.get("entrenador")));

        pokemon.updateMany(
                Filters.or(
                        Filters.eq("name","Pikachu"),
                        Filters.eq("name","Charizard")
                ),
                Updates.set("entrenador","Ash Mostaza")
        );

        System.out.println("\nDespues de actualizar datos:");
        pokemon.find(
                Filters.or(
                        Filters.eq("name","Pikachu"),
                        Filters.eq("name","Charizard")
                )
        ).forEach(document -> System.out.println(document.get("name") + " pertenece a " + document.get("entrenador")));
    }

    //    Uy perdón, era Ash Ketchup, elimina el campo totalmente.
    public void Query20() {
        System.out.println("Antes de actualizar datos:");
        pokemon.find(
                Filters.or(
                        Filters.eq("name","Pikachu"),
                        Filters.eq("name","Charizard")
                )
        ).forEach(document -> System.out.println(document.get("name") + " pertenece a " + document.get("entrenador")));

        pokemon.updateMany(
                new Document(),
                Updates.unset("entrenador")
        );

        System.out.println("\nDespues de actualizar datos:");
        pokemon.find(
                Filters.or(
                        Filters.eq("name","Pikachu"),
                        Filters.eq("name","Charizard")
                )
        ).forEach(document -> System.out.println(document.get("name") + " pertenece a " + document.get("entrenador")));
    }

    //    Elimina aquellos Pokémon que midan más de 200 cm.
    public void Query21() {
        System.out.println("Antes de eliminar datos:");
        pokemon.find(Filters.gt("height",200))
                .forEach(document -> System.out.println(document.get("name") + " mide " + document.get("height")));

        pokemon.deleteMany(Filters.gt("height",200));

        System.out.println("\nDespues de eliminar datos:");
        pokemon.find(Filters.gt("height",200))
                .forEach(document -> System.out.println(document.get("name") + " mide " + document.get("height")));
    }

    //    Elimina al primer Pokémon legendario que se encuentre.
    public void Query22() {
        System.out.println("Antes de eliminar datos:");
        pokemon.find(Filters.eq("is_legendary",true))
                .forEach(document -> System.out.println(document.get("name") + " es legendario "));

        pokemon.deleteOne(Filters.eq("is_legendary",true));

        System.out.println("\nDespues de eliminar datos:");
        pokemon.find(Filters.eq("is_legendary",true))
                .forEach(document -> System.out.println(document.get("name") + " es legendario "));
    }
}
