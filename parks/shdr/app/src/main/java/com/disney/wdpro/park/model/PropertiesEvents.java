package com.disney.wdpro.park.model;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class PropertiesEvents {
    private AnimationDates animationDates;
    private String eventID;
    private double fadeInDuration;
    private double fadeOutDuration;
    private int totalDuration;
    private String video;
    private String videoLocalAddress;

    public AnimationDates getAnimationDates() {
        return this.animationDates;
    }

    public String getEventID() {
        return this.eventID;
    }

    public double getFadeInDuration() {
        return this.fadeInDuration;
    }

    public double getFadeOutDuration() {
        return this.fadeOutDuration;
    }

    public int getTotalDuration() {
        return this.totalDuration;
    }

    public String getVideo() {
        return this.video;
    }

    public String getVideoLocalAddress() {
        return this.videoLocalAddress;
    }

    public void setVideoLocalAddress(String str) {
        this.videoLocalAddress = str;
    }
}
