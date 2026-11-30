package com.disney.wdpro.ticketcommerce.mvp.models;

import java.io.Serializable;

/* JADX INFO: loaded from: classes28.dex */
public class TicketConfigurationCMSContent implements Serializable {
    private String button;
    private String title;
    private String validityDatesDisclaimer;

    public TicketConfigurationCMSContent(String str, String str2, String str3) {
        this.title = str;
        this.button = str2;
        this.validityDatesDisclaimer = str3;
    }

    public String getButton() {
        return this.button;
    }

    public String getTitle() {
        return this.title;
    }

    public String getValidityDatesDisclaimer() {
        return this.validityDatesDisclaimer;
    }
}
