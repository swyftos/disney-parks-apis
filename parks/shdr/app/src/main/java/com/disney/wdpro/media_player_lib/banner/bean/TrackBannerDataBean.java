package com.disney.wdpro.media_player_lib.banner.bean;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public abstract class TrackBannerDataBean {
    private int videoCompletePercentage;
    private String facilityId = "";
    private String screenType = "";
    private String videoName = "";
    private String entityType = "";
    private Boolean isVideoStartPlayTrack = Boolean.FALSE;

    public final String getEntityType() {
        return this.entityType;
    }

    public final String getFacilityId() {
        return this.facilityId;
    }

    public final String getScreenType() {
        return this.screenType;
    }

    public final int getVideoCompletePercentage() {
        return this.videoCompletePercentage;
    }

    public final String getVideoName() {
        return this.videoName;
    }

    public final Boolean isVideoStartPlayTrack() {
        return this.isVideoStartPlayTrack;
    }

    public final void setEntityType(String str) {
        this.entityType = str;
    }

    public final void setFacilityId(String str) {
        this.facilityId = str;
    }

    public final void setScreenType(String str) {
        this.screenType = str;
    }

    public final void setVideoCompletePercentage(int i) {
        this.videoCompletePercentage = i;
    }

    public final void setVideoName(String str) {
        this.videoName = str;
    }

    public final void setVideoStartPlayTrack(Boolean bool) {
        this.isVideoStartPlayTrack = bool;
    }
}
