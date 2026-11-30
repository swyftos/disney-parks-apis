package com.disney.wdpro.ticketcommerce.mvp.models;

import java.io.Serializable;

/* JADX INFO: loaded from: classes28.dex */
public class TicketConfirmPurchaseCMSContent implements Serializable {
    private String button;
    private String title;

    public TicketConfirmPurchaseCMSContent(String str, String str2) {
        this.title = str;
        this.button = str2;
    }

    public String getButton() {
        return this.button;
    }

    public String getTitle() {
        return this.title;
    }
}
