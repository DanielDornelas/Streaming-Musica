import java.util.ArrayList;

public class StreamingMusica {

    public static void main(String[] args) {

        // MÚSICAS

        Musica m1 = new Musica(
                "Numb",
                "Linkin Park",
                210,
                "Rock"
        );

        Musica m2 = new Musica(
                "Blinding Lights",
                "The Weeknd",
                200,
                "Pop"
        );

        // PLAYLISTS

        Playlist p1 =
                new Playlist("Treino");

        PlaylistFavoritas p2 =
                new PlaylistFavoritas("Favoritas");

        p1.adicionarMusica(m1);

        p2.adicionarMusica(m1);
        p2.adicionarMusica(m2);

        // POLIMORFISMO

        ArrayList<Usuario> usuarios =
                new ArrayList<>();

        usuarios.add(
                new UsuarioFree("Ana")
        );

        usuarios.add(
                new UsuarioPremium(
                        "Carlos",
                        "Mensal"
                )
        );

        usuarios.add(
                new UsuarioAdmin("João")
        );

        // PROCESSAMENTO POLIMÓRFICO

        for (Usuario u : usuarios) {

            System.out.println("\n================");

            System.out.println(
                    "Usuário: "
                            + u.getNome()
            );

            u.reproduzirMusica(m1);

            // instanceof + casting

            if (u instanceof UsuarioPremium) {

                UsuarioPremium premium =
                        (UsuarioPremium) u;

                System.out.println(
                        "💎 Plano: "
                                + premium.getPlano()
                );
            }

            else if (u instanceof UsuarioFree) {

                System.out.println(
                        "🆓 Usuário gratuito"
                );
            }

            else if (u instanceof UsuarioAdmin) {

                System.out.println(
                        "🛠 Usuário administrador"
                );
            }
        }

        // LISTAR PLAYLISTS

        System.out.println("\n================");

        p1.listarMusicas();

        p2.listarMusicas();
    }
}