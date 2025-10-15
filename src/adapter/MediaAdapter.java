package adapter;

public class MediaAdapter implements MediaPlayer {

    private final AdvancedMediaPlayer advancedMusicPlayer;

    public MediaAdapter(String audioType) {
        // Подбираем нужный адаптируемый плеер под формат
        if ("vlc".equalsIgnoreCase(audioType)) {
            this.advancedMusicPlayer = new VlcPlayer();
        } else if ("mp4".equalsIgnoreCase(audioType)) {
            this.advancedMusicPlayer = new Mp4Player();
        } else {
            throw new IllegalArgumentException("Unsupported format for adapter: " + audioType);
        }
    }

    @Override
    public void play(String audioType, String fileName) {
        if ("vlc".equalsIgnoreCase(audioType)) {
            advancedMusicPlayer.playVlc(fileName);
        } else if ("mp4".equalsIgnoreCase(audioType)) {
            advancedMusicPlayer.playMp4(fileName);
        } else {
            throw new IllegalStateException("Adapter invoked with unsupported format: " + audioType);
        }
    }
}
