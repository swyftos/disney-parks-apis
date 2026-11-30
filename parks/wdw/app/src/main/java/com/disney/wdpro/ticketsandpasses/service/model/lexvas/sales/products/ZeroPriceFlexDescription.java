package com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* JADX INFO: loaded from: classes29.dex */
public class ZeroPriceFlexDescription {

    @SerializedName("description")
    private List<Policies.Description> descriptionsList;

    public List<Policies.Description> getDescriptionsList() {
        return this.descriptionsList;
    }
}
