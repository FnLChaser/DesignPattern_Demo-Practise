package org.xlys.tech.design.structuralPattern.adapterPattern.original;

import org.xlys.tech.design.structuralPattern.adapterPattern.adapter.MediaAdapter;

public class AudioPlayer implements MediaPlayer {

    private MediaAdapter mediaAdapter;

    @Override
    public void play(String audioType, String fileName) {
        if (audioType.equalsIgnoreCase("MP3")) {
            System.out.println("Audio playing MP3 music:" + fileName);
        } else if (audioType.equalsIgnoreCase("VLC") || audioType.equalsIgnoreCase("MP4")) { // extend the extra functions by introduce the adapter(function adapter)
            this.mediaAdapter = new MediaAdapter(audioType);
            this.mediaAdapter.play(audioType, fileName);
        }else {
            throw  new UnsupportedOperationException("Not supported yet.");
        }
    }
}
