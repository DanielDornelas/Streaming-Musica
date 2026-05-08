public class UsuarioPremium extends Usuario {

    private String plano;

    public UsuarioPremium(String nome,
                          String plano) {

        super(nome);

        this.plano = plano;
    }

    @Override
    public void reproduzirMusica(Musica musica) {

        System.out.println(
                "🎧 Reprodução em alta qualidade"
        );

        super.reproduzirMusica(musica);
    }

    public String getPlano() {
        return plano;
    }
}