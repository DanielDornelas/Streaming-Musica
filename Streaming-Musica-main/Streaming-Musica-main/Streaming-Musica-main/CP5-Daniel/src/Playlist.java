import java.util.ArrayList;

public class Playlist {

    private String nome;
    protected ArrayList<Musica> musicas =
            new ArrayList<>();

    public Playlist(String nome) {
        this.nome = nome.toUpperCase();
    }

    public void adicionarMusica(Musica musica) {

        musicas.add(musica);

        System.out.println("✅ Música adicionada.");
    }

    public void removerMusica(Musica musica) {

        musicas.remove(musica);

        System.out.println("❌ Música removida.");
    }

    public void listarMusicas() {

        if (musicas.isEmpty()) {

            System.out.println("Playlist vazia.");
            return;
        }

        System.out.println("\n🎵 MÚSICAS:");

        for (int i = 0; i < musicas.size(); i++) {

            Musica m = musicas.get(i);

            System.out.println(
                    (i + 1) + " | "
                            + m.getTitulo()
                            + " | "
                            + m.getArtista()
            );
        }
    }

    public double getDuracaoTotal() {

        double total = 0;

        for (Musica m : musicas) {
            total += m.getDuracaoSegundos();
        }

        return total;
    }

    public int getQuantidadeMusicas() {
        return musicas.size();
    }

    public boolean temMusica() {
        return !musicas.isEmpty();
    }

    // GETTERS E SETTERS

    public String getNome() {
        return nome;
    }

    public ArrayList<Musica> getMusicas() {
        return musicas;
    }
}