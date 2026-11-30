package com.disney.wdpro.ticketcommerce.mvp.models;

import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.Policies;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class TicketCustomizationCMSContent implements Serializable {
    private String button;
    private String flexCurrentSelection;
    private String title;
    private List<Policies.Description> zeroPriceFlexDescriptions;

    public TicketCustomizationCMSContent(String str, String str2, String str3, List<Policies.Description> list) {
        this.title = str;
        this.button = str2;
        this.flexCurrentSelection = str3;
        this.zeroPriceFlexDescriptions = list;
    }

    public String getButton() {
        return this.button;
    }

    public String getFlexCurrentSelection() {
        return this.flexCurrentSelection;
    }

    public String getTitle() {
        return this.title;
    }

    public List<Policies.Description> getZeroPriceFlexDescriptions() {
        return this.zeroPriceFlexDescriptions;
    }
}
