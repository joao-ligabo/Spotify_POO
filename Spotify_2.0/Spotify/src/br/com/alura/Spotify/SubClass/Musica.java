package br.com.alura.Spotify.SubClass;

import br.com.alura.Spotify.Interfaces.Classificavel;
import br.com.alura.Spotify.PrincipalClass.Audio;

public class Musica extends Audio implements Classificavel {

    private String artista;

    public Musica(String titulo, double duracao, String artista , double somaDasAvaliacoes) {
        super(titulo, duracao, somaDasAvaliacoes); // chama o construtor da classe mãe
        this.artista = artista;
    }

    public String getArtista() {
        return artista;
    }

    public void setArtista(String artista) {
        this.artista = artista;
    }

    @Override
    public int getClassificacao() {
        if (getSomaDasAvaliacoes() >= 7) {
            return 5;
        } else if (getSomaDasAvaliacoes() < 7) {
            return 4;
        } else if (getSomaDasAvaliacoes() < 5) {
            return 3;
        } else if (getSomaDasAvaliacoes() < 4) {
            return 2;
        } else if (getSomaDasAvaliacoes() < 2) {
            return 1;
        }
        return 0;
    }
}
