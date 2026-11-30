package com.disney.wdpro.facility.dto;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class ContextDTO {
    private boolean autoPaginate;
    private String backgroundHexEnd;
    private String backgroundHexStart;
    private boolean closeButtonOnLastCard;
    private int hoursBetweenShowing;
    private String osEnabled;

    public boolean getAutoPaginate() {
        return this.autoPaginate;
    }

    public boolean getCloseButtonOnLastCard() {
        return this.closeButtonOnLastCard;
    }

    public String getBackgroundHexStart() {
        return this.backgroundHexStart;
    }

    public String getBackgroundHexEnd() {
        return this.backgroundHexEnd;
    }

    public String getOsEnabled() {
        return this.osEnabled;
    }

    public int getHoursBetweenShowing() {
        return this.hoursBetweenShowing;
    }
}
