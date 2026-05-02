package StructuralPatterns.Adapter;

public class AudioPlayer implements MediaPlayer{
     public void play(String fileType, String fileName) {

        if(fileType.equalsIgnoreCase("mp3")) {
            System.out.println("Playing MP3: " + fileName);
        }
        else {
            MediaAdapter adapter = new MediaAdapter(fileType);
            adapter.play(fileType, fileName);
        }
    }
    
    
}
