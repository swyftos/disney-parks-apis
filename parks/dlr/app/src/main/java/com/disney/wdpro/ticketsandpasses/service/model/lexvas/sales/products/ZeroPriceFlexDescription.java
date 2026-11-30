package com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products;

import com.disney.wdpro.ticketsandpasses.CouchbaseResourceConstants;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class ZeroPriceFlexDescription {

    @SerializedName(CouchbaseResourceConstants.DESCRIPTION)
    private List<Policies.Description> descriptionsList;

    public List<Policies.Description> getDescriptionsList() {
        return this.descriptionsList;
    }
}
