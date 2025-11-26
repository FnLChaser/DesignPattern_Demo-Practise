package org.xlys.tech.design.structuralPattern.adapterPattern.incompatibleProvider;

public class VlcMediaPlayer implements AdvancedMediaPlayer {
    @Override
    public void playMP4(String fileName) {
        // not support this kind of media
    }

    @Override
    public void playVlc(String fileName) {
        System.out.println("VLCMediaPlayer playing VLC music:" + fileName);
    }
}
