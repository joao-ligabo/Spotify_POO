package br.com.alura.Spotify.Mains;

import br.com.alura.Spotify.Interfaces.Classificavel;
import br.com.alura.Spotify.PrincipalClass.Audio;
import br.com.alura.Spotify.SubClass.*;
import br.com.alura.Spotify.Interfaces.ClassificacaoFinal;
import java.util.*;

public class CatalogoAudio {

    Scanner input = new Scanner(System.in);

    private List<Audio> audios = new ArrayList<>();

    //Adicionar os audios a Lista

    public void adicionar(Audio audio) {
        this.audios.add(audio);
    }

    public void escolhaUsuario() {
        System.out.println("------ Spotify 2.0 ------ ");
        System.out.println("Seja bem vindo ao nosso aplicativo de audios!");
        System.out.print("Digite seu nome: ");
        String nome = input.nextLine();
        System.out.println("O que voce quer ouvir no momento " + nome + "? ");
        System.out.println(" 1- Musica , 2- Podcast , 3- Audiobook , 4- Shows Gravados");
        System.out.print(" Escolha uma opcao: ");
        String opcaoUsuario = input.nextLine();
        System.out.println("----------------------------------------------------------");

        for (Audio a : audios) {
            if (opcaoUsuario.equals("1") && a instanceof Musica) {
                System.out.println("🎵 Música: " + a.getTitulo());
                System.out.println("Cantor: " + ((Musica) a).getArtista());
                System.out.println("Duração da musica: " + a.getDuracaoEmMinutos() + " minutos");
                System.out.println("Media da musica: " + a.pegaMedia());
                ClassificacaoFinal filtro = new ClassificacaoFinal();
                filtro.filtra((Classificavel) a);

                System.out.println("Voce quer tocar a musica? (s/n)");
                String opcaoReroducao = input.nextLine();

                if (opcaoReroducao.equals("s")) {
                    System.out.println("Preparando sua Musica....");
                    System.out.println("Curti esse SOM!");
                } else if (opcaoReroducao.equals("n")) {
                    System.out.println("Saindo do sistema....");
                }
                System.out.println("----------------------------------------------------------");

            } else if (opcaoUsuario.equals("2") && a instanceof PodCast) {
                System.out.println("🎙 Podcast: " + a.getTitulo());
                System.out.println("Apresentador: " + ((PodCast) a).getApresentador());
                System.out.println("Duração do PodCast: " + a.getDuracaoEmMinutos() + " minutos");
                System.out.println("Media do PodCast: " + a.pegaMedia());
                ClassificacaoFinal filtro = new ClassificacaoFinal();
                filtro.filtra((Classificavel) a);

                System.out.println("Voce quer rodar o PodCast? (s/n)");
                String opcaoReroducao = input.nextLine();

                if (opcaoReroducao.equals("s")) {
                    System.out.println("Preparando seu PodCast....");
                    System.out.println("Curti esse Bate papo!");
                } else if (opcaoReroducao.equals("n")) {
                    System.out.println("Saindo do sistema....");
                }

                System.out.println("----------------------------------------------------------");

            } else if (opcaoUsuario.equals("3") && a instanceof AudioBook) {
                System.out.println("📘 Audiobook: " + a.getTitulo());
                System.out.println("Leitor: " + ((AudioBook) a).getLeitor());
                System.out.println("Duração do AudioBook: " + a.getDuracaoEmMinutos() + " minutos");
                System.out.println("Media do AudioBook: " + a.pegaMedia());
                ClassificacaoFinal filtro = new ClassificacaoFinal();
                filtro.filtra((Classificavel) a);

                System.out.println("Voce quer ouvir essa historia? (s/n)");
                String opcaoReroducao = input.nextLine();

                if (opcaoReroducao.equals("s")) {
                    System.out.println("Preparando sua Historia....");
                    System.out.println("Curti essa Historia!");
                } else if (opcaoReroducao.equals("n")) {
                    System.out.println("Saindo do sistema....");
                }
                System.out.println("----------------------------------------------------------");

            } else if (opcaoUsuario.equals("4") && a instanceof ShowsGravados) {
                System.out.println("🎵 Show: " + a.getTitulo());
                System.out.println("Cantor: " + ((ShowsGravados) a).getCantor());
                System.out.println("Duração do show: " + a.getDuracaoEmMinutos() + " minutos");
                System.out.println("Media do Show Gravado: " + a.pegaMedia());
                ClassificacaoFinal filtro = new ClassificacaoFinal();
                filtro.filtra((Classificavel) a);

                System.out.println("Voce quer tocar o Show? (s/n)");
                String opcaoReroducao = input.nextLine();

                if (opcaoReroducao.equals("s")) {
                    System.out.println("Preparando seu Show....");
                    System.out.println("Curti esse SOM!");
                } else if (opcaoReroducao.equals("n")) {
                    System.out.println("Saindo do sistema....");
                }
                System.out.println("----------------------------------------------------------");
            }
        }

    }

}
