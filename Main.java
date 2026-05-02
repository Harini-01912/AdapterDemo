package StructuralPatterns.Adapter;

public class Main {
    public static void main(String[] args) {

        MediaPlayer player = new AudioPlayer();

        player.play("mp3", "song.mp3");     // direct
        player.play("mp4", "video.mp4");    // via adapter
        player.play("vlc", "movie.vlc");    // via adapter
        player.play("avi", "clip.avi");     // unsupported

    }
}