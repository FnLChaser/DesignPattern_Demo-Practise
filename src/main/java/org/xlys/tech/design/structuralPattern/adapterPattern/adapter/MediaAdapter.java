package org.xlys.tech.design.structuralPattern.adapterPattern.adapter;

import org.xlys.tech.design.structuralPattern.adapterPattern.incompatibleProvider.AdvancedMediaPlayer;
import org.xlys.tech.design.structuralPattern.adapterPattern.incompatibleProvider.MP4MediaPlayer;
import org.xlys.tech.design.structuralPattern.adapterPattern.incompatibleProvider.VlcMediaPlayer;
import org.xlys.tech.design.structuralPattern.adapterPattern.original.MediaPlayer;

public class MediaAdapter implements MediaPlayer {

    private AdvancedMediaPlayer advancedMediaPlayer;

    public MediaAdapter(String audioType) {
        if (audioType.equals("VLC")) {
            advancedMediaPlayer = new VlcMediaPlayer();
        }else if (audioType.equals("MP4")) {
            advancedMediaPlayer = new MP4MediaPlayer();
        }
    }


    /**
     *  encapsulate the incompatible functions into original function and make it adaptable.
     * */
    @Override
    public void play(String audioType, String fileName) {
        switch (audioType) {
            case "MP4":
                this.advancedMediaPlayer.playMP4(fileName);
                break;
            case "VLC":
                this.advancedMediaPlayer.playVlc(fileName);
                break;
            default:
                System.out.println("Not supported audio type");

        }
    }
}
