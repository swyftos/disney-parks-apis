package com.disney.wdpro.ticketcommerce.ui.model;

/* JADX INFO: loaded from: classes28.dex */
public class ExtendedDetail {
    private String detail;
    private int endBoldPosition;
    private int icon;
    private int startBoldPosition;

    public ExtendedDetail(String str, int i, int i2, int i3) {
        this.detail = str;
        this.icon = i;
        this.startBoldPosition = i2;
        this.endBoldPosition = i3;
    }

    public String getDetail() {
        return this.detail;
    }

    public int getEndBoldPosition() {
        return this.endBoldPosition;
    }

    public int getIcon() {
        return this.icon;
    }

    public int getStartBoldPosition() {
        return this.startBoldPosition;
    }
}
