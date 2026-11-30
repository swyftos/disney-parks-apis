package com.disney.wdpro.ticketcommerce.mvp.models;

import java.io.Serializable;

/* JADX INFO: loaded from: classes28.dex */
public class TicketConfirmationCMSContent implements Serializable {
    private String title;

    public TicketConfirmationCMSContent(String str) {
        this.title = str;
    }

    public String getTitle() {
        return this.title;
    }
}
