package com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products;

import com.google.common.base.p;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class ProductNames implements Serializable {
    private Name standardName;

    @SerializedName("WDPRO Cart Plus Ticket Only")
    private p<Name> wdproCartPlusTicketOnly = p.a();
    private Name wdproMobileName;

    public Name getStandardName() {
        return this.standardName;
    }

    public p<Name> getWdproCartPlusTicketOnly() {
        return this.wdproCartPlusTicketOnly;
    }

    public Name getWdproMobileName() {
        return this.wdproMobileName;
    }
}
