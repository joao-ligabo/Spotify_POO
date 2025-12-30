package br.com.alura.Spotify.Mains;

import br.com.alura.Spotify.SubClass.*;

public class InicializadorDados {
    public static void carregar(CatalogoAudio catalogo){

        // Musica
        catalogo.adicionar(new Musica("High Fashion",2.30,"Matue" , 10 ));

        // podcast
        catalogo.adicionar(new PodCast("Neymar", 80, "Podpah" , 8));

        // Shows Gravados
        catalogo.adicionar(new ShowsGravados("Turne Mundial", 140, "Marilia Mendonça" , 9));

        //AudioBook
        catalogo.adicionar(new AudioBook("Pequeno Principe", 180, "Luisa de Castro" , 10));
    }
}
