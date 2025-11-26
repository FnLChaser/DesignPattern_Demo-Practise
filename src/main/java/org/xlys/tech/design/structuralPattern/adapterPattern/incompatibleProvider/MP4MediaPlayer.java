package org.xlys.tech.design.structuralPattern.adapterPattern.incompatibleProvider;

public class MP4MediaPlayer implements AdvancedMediaPlayer {
    @Override
    public void playMP4(String fileName) {
        System.out.println("MP4MediaPlayer playing MP4 music:" + fileName);
    }

    @Override
    public void playVlc(String fileName) {
        // not support this kind of media
    }
}
