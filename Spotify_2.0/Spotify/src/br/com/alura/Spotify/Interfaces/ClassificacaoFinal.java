package br.com.alura.Spotify.Interfaces;

public class ClassificacaoFinal {

    public void filtra(Classificavel classificavel){
        if (classificavel.getClassificacao() >= 4 ){
            System.out.println("Este está entre os favoritos");
        } else if (classificavel.getClassificacao() <= 2){
            System.out.println("Muito bem avaliado no momento");
        } else {
            System.out.println("Coloque na sua lista para ouvir depois");
        }
    }

}
