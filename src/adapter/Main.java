package adapter;

public class Main {
    public static void main(String[] args) {
        MediaPlayer player = new AudioPlayer();

        player.play("mp3", "dreams.mp3");
        player.play("mp4", "movie.mp4");
        player.play("vlc", "lecture.vlc");
        player.play("flac", "album.flac"); // формат не поддержан
    }
}
