package com.go.disney.disneycruise.athome.model.reservation;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class Guest implements Serializable {

    @SerializedName("ageGroup")
    private String ageGroup;

    @SerializedName("id")
    private String id;

    @SerializedName("invoice")
    private Invoice invoice;

    public void setId(String id) {
        this.id = id;
    }

    public String getId() {
        return this.id;
    }

    public void setInvoice(Invoice invoice) {
        this.invoice = invoice;
    }

    public Invoice getInvoice() {
        return this.invoice;
    }

    public String getAgeGroup() {
        return this.ageGroup;
    }

    public void setAgeGroup(String ageGroup) {
        this.ageGroup = ageGroup;
    }
}
