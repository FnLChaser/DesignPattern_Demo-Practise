package org.xlys.tech.design.structuralPattern.adapterPattern;

import org.xlys.tech.design.structuralPattern.adapterPattern.original.AudioPlayer;
import org.xlys.tech.design.structuralPattern.adapterPattern.original.MediaPlayer;

import java.util.List;
import java.util.Map;

public class AdapterPatternDemo {


    public static void main(String[] args) {
        AudioPlayer audioPlayer = new AudioPlayer();
        Map<String, String> medias = Map.of("MP3", "JayChou.qilixiang...", "MP4", "Chen Daoming. Comeback", "VLC", "VLC Imax studio presents");
        medias.forEach(audioPlayer::play);
    }
}
