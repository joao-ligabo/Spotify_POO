package br.com.alura.Spotify.Mains;

import br.com.alura.Spotify.Interfaces.ClassificacaoFinal;
import br.com.alura.Spotify.SubClass.Musica;

public class Main {
    public static void main(String[] args){
        ClassificacaoFinal classificacao = new ClassificacaoFinal();
        CatalogoAudio catalogo = new CatalogoAudio();

        InicializadorDados.carregar(catalogo);

        catalogo.escolhaUsuario();



    }
}
