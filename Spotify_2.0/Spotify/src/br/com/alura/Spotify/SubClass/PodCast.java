package br.com.alura.Spotify.SubClass;

import br.com.alura.Spotify.Interfaces.Classificavel;
import br.com.alura.Spotify.PrincipalClass.Audio;

public class PodCast extends Audio implements Classificavel {

    private String apresentador;

    public PodCast(String titulo, int duracao, String apresentador, double somaDasAvaliacoes) {
        super(titulo, duracao, somaDasAvaliacoes); // chama o construtor da classe mãe
        this.apresentador = apresentador;
    }

    public String getApresentador() {
        return apresentador;
    }

    public void setApresentador(String apresentador) {
        this.apresentador = apresentador;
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
