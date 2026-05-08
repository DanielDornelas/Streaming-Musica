public class Musica {

    private String titulo;
    private String artista;
    private double duracaoSegundos;
    private String genero;

    private final String[] GENEROS_VALIDOS = {
            "Pop", "Rock", "Jazz",
            "Eletrônica", "Hip-Hop", "Clássica"
    };

    public Musica(String titulo, String artista,
                  double duracaoSegundos, String genero) {

        this.titulo = titulo;
        this.artista = artista;
        this.duracaoSegundos = duracaoSegundos;
        setGenero(genero);
    }

    public void exibir() {
        System.out.println("--------------------");
        System.out.println("🎵 " + titulo);
        System.out.println("👤 Artista: " + artista);
        System.out.println("🎼 Gênero: " + genero);
        System.out.println("⏱ Duração: " + duracaoSegundos + " segundos");
    }

    public boolean contemTitulo(String busca) {
        return titulo.toLowerCase()
                .contains(busca.toLowerCase());
    }

    // GETTERS E SETTERS

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {

        if (titulo == null || titulo.trim().isEmpty()) {
            System.out.println("❌ Título inválido.");
            return;
        }

        this.titulo = titulo;
    }

    public String getArtista() {
        return artista;
    }

    public void setArtista(String artista) {

        if (artista == null || artista.trim().isEmpty()) {
            System.out.println("❌ Artista inválido.");
            return;
        }

        this.artista = artista;
    }

    public double getDuracaoSegundos() {
        return duracaoSegundos;
    }

    public void setDuracaoSegundos(double duracaoSegundos) {

        if (duracaoSegundos <= 0) {
            System.out.println("❌ Duração inválida.");
            return;
        }

        this.duracaoSegundos = duracaoSegundos;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {

        for (String g : GENEROS_VALIDOS) {

            if (g.equalsIgnoreCase(genero)) {
                this.genero = g;
                return;
            }
        }

        System.out.println("❌ Gênero inválido.");
    }
}