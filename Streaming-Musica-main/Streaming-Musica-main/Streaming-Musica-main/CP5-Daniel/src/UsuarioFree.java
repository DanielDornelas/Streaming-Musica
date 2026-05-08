public class UsuarioFree extends Usuario {

    private int contadorReproducoes;

    public UsuarioFree(String nome) {
        super(nome);
    }

    @Override
    public void reproduzirMusica(Musica musica) {

        contadorReproducoes++;

        if (contadorReproducoes % 3 == 0) {

            System.out.println(
                    "📢 PROPAGANDA..."
            );
        }

        super.reproduzirMusica(musica);
    }
}