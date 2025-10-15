package adapter;

public class AudioPlayer implements MediaPlayer {

    @Override
    public void play(String audioType, String fileName) {
        if ("mp3".equalsIgnoreCase(audioType)) {
            System.out.println("Playing MP3 file: " + fileName);
            return;
        }

        // Для других форматов подключаем адаптер
        try {
            MediaAdapter mediaAdapter = new MediaAdapter(audioType);
            mediaAdapter.play(audioType, fileName);
        } catch (IllegalArgumentException e) {
            System.out.println("Unsupported audio type: " + audioType + " (" + e.getMessage() + ")");
        }
    }
}
