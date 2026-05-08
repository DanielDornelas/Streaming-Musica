public class PlaylistFavoritas extends Playlist {

    public PlaylistFavoritas(String nome) {
        super(nome);
    }

    @Override
    public void listarMusicas() {

        System.out.println("\n⭐ PLAYLIST FAVORITAS ⭐");

        super.listarMusicas();
    }
}