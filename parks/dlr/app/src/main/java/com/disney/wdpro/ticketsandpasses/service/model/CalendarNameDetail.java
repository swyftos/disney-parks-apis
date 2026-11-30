package com.disney.wdpro.ticketsandpasses.service.model;

import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class CalendarNameDetail implements Serializable {
    private final String html;
    private final String text;

    public CalendarNameDetail(String str, String str2) {
        this.text = str;
        this.html = str2;
    }

    public String getHtml() {
        return this.html;
    }

    public String getText() {
        return this.text;
    }
}
