package com.go.disney.disneycruise.athome.model.myplans;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class Dine implements Serializable {

    @SerializedName("canViewActivities")
    @Expose
    private boolean canViewActivities;

    @SerializedName("enabled")
    @Expose
    private boolean enabled;

    @SerializedName("reason")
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
