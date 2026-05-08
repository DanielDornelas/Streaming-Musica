import java.util.ArrayList;

public class Usuario {

    protected String nome;

    protected ArrayList<Playlist> playlists =
            new ArrayList<>();

    public Usuario(String nome) {

        validarNome(nome);

        this.nome = nome;
    }

    public void reproduzirMusica(Musica musica) {

        System.out.println(
                "🎵 Reproduzindo: "
                        + musica.getTitulo()
        );
    }

    public final void validarNome(String nome) {

        if (nome == null || nome.trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Nome inválido."
            );
        }
    }

    public void adicionarPlaylist(Playlist playlist) {

        playlists.add(playlist);
    }

    public void listarPlaylists() {

        System.out.println("\n📂 PLAYLISTS:");

        for (int i = 0; i < playlists.size(); i++) {

            System.out.println(
                    (i + 1)
                            + " | "
                            + playlists.get(i).getNome()
            );
        }
    }

    // GETTERS

    public String getNome() {
        return nome;
    }

    public ArrayList<Playlist> getPlaylists() {
        return playlists;
    }
}