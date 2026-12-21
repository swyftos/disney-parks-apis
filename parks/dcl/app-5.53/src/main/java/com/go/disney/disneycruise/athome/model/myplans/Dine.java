package com.go.disney.disneycruise.athome.model.myplans;

import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class Dine implements Serializable {

    @SerializedName("canViewActivities")
    @Expose
    private boolean canViewActivities;

    @SerializedName("enabled")
    @Expose
    private boolean enabled;

    @SerializedName(AnalyticsConstants.REASON_EVENT_ATTRIBUTE)
    @Expose
    private String reason;

    public boolean getEnabled() {
        return this.enabled;
    }

    public void setEnabled(boolean value) {
        this.enabled = value;
    }

    public String getReason() {
        return this.reason;
    }

    public void setReason(String value) {
        this.reason = value;
    }

    public boolean getCanViewActivities() {
        return this.canViewActivities;
    }

    public void setCanViewActivities(boolean canViewActivities) {
        this.canViewActivities = canViewActivities;
    }
}
