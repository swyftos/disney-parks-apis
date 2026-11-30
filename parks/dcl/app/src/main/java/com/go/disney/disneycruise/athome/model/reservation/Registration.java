package com.go.disney.disneycruise.athome.model.reservation;

import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
class Registration implements Serializable {

    @SerializedName(AnalyticsConstants.END_DATE_REASON)
    private String endDate;

    @SerializedName("modifiable")
    private boolean modifiable;

    @SerializedName("registered")
    private boolean registered;

    @SerializedName(AnalyticsConstants.START_DATE_REASON)
    private String startDate;

    Registration() {
    }

    public boolean isRegistered() {
        return this.registered;
    }

    public void setRegistered(boolean registered) {
        this.registered = registered;
    }

    public boolean isModifiable() {
        return this.modifiable;
    }

    public void setModifiable(boolean modifiable) {
        this.modifiable = modifiable;
    }

    public String getStartDate() {
        return this.startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return this.endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }
}
