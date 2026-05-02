package StructuralPatterns.Adapter;

public class MediaAdapter {
    MediaPlayer player;
    String fileType;
    String fileName;
    AdvancedMediaPlayer adv;
    MediaAdapter(String fileType){
        if(fileType.equalsIgnoreCase("mp4")){
            adv=new MP4Player();
        }
    }
    void play(String fileType,String fileName){
        if(fileType.equalsIgnoreCase("mp4")) {
            adv.playMP4(fileName);
        } 
    }
        

    
}
