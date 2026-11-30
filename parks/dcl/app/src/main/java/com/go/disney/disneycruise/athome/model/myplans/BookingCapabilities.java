package com.go.disney.disneycruise.athome.model.myplans;

import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class BookingCapabilities implements Serializable {

    @SerializedName("dine")
    @Expose
    private Dine dine;

    @SerializedName(AnalyticsConstants.NURSERY_SELFSERVICE_TYPE)
    @Expose
    private Dine nursery;

    @SerializedName("onboard")
    @Expose
    private Dine onboard;

    @SerializedName("onshore")
    @Expose
    private Dine onshore;

    @SerializedName("spa")
    @Expose
    private Dine spa;

    public Dine getNursery() {
        return this.nursery;
    }

    public void setNursery(Dine value) {
        this.nursery = value;
    }

    public Dine getOnshore() {
        return this.onshore;
    }

    public void setOnshore(Dine value) {
        this.onshore = value;
    }

    public Dine getDine() {
        return this.dine;
    }

    public void setDine(Dine value) {
        this.dine = value;
    }

    public Dine getSPA() {
        return this.spa;
    }

    public void setSPA(Dine value) {
        this.spa = value;
    }

    public Dine getOnboard() {
        return this.onboard;
    }

    public void setOnboard(Dine value) {
        this.onboard = value;
    }
}
