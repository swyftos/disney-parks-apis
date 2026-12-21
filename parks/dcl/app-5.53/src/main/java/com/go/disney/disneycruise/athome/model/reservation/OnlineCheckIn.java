package com.go.disney.disneycruise.athome.model.reservation;

import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class OnlineCheckIn implements Serializable {

    @SerializedName("allowed")
    private Boolean allowed;

    @SerializedName("canModifyOlci")
    private Boolean canModifyOlci;

    @SerializedName(AnalyticsConstants.END_DATE_REASON)
    private String endDate;

    @SerializedName("olciDisabled")
    private Boolean olciDisabled;

    @SerializedName("olciResStatus")
    private OlciResStatus olciResStatus;

    @SerializedName(AnalyticsConstants.START_DATE_REASON)
    private String startDate;

    public Boolean isAllowed() {
        return this.allowed;
    }

    public String getEndDate() {
        return this.endDate;
    }

    public String getStartDate() {
        return this.startDate;
    }

    public Boolean isOlciDisabled() {
        return this.olciDisabled;
    }

    public OlciResStatus getOlciResStatus() {
        return this.olciResStatus;
    }

    public boolean getCanModifyOlci() {
        Boolean bool = this.canModifyOlci;
        return bool != null && bool.booleanValue();
    }
}
