package com.go.disney.disneycruise.data.content.model;

import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class Voyage implements Serializable {

    @SerializedName(AnalyticsConstants.END_DATE_REASON)
    private String endDate;

    @SerializedName("endTime")
    private String endTime;

    @SerializedName("number")
    private String number;

    @SerializedName(AnalyticsConstants.START_DATE_REASON)
    private String startDate;

    @SerializedName("startTime")
    private String startTime;

    public String getStartTime() {
        return this.startTime;
    }

    public String getStartDate() {
        return this.startDate;
    }

    public String getEndTime() {
        return this.endTime;
    }

    public String getEndDate() {
        return this.endDate;
    }

    public String getNumber() {
        return this.number;
    }

    public boolean isNullOrEmpty() {
        String str = this.startTime;
        if (str == null || this.endTime == null || this.startDate == null || this.endDate == null || this.number == null) {
            return true;
        }
        return str.isEmpty() && this.endTime.isEmpty() && this.startDate.isEmpty() && this.endDate.isEmpty() && this.number.isEmpty();
    }
}
