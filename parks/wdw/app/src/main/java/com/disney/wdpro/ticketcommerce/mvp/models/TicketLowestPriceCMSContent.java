package com.disney.wdpro.ticketcommerce.mvp.models;

import java.io.Serializable;

/* JADX INFO: loaded from: classes28.dex */
public class TicketLowestPriceCMSContent implements Serializable {
    private String description;
    private String title;

    public TicketLowestPriceCMSContent(String str, String str2) {
        this.title = str;
        this.description = str2;
    }

    public String getDescription() {
        return this.description;
    }

    public String getTitle() {
        return this.title;
    }
}
