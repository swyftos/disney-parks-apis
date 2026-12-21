package com.go.disney.disneycruise.athome.model.reservation;

import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.WebConstants;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class Day implements Serializable {

    @SerializedName(AnalyticsConstants.AT_SEA)
    private boolean atSea;

    @SerializedName(WebConstants.DATE)
    private String date;

    @SerializedName("day")
    private int day;

    @SerializedName(OnBoardMetricsAnalyticsConstants.PORTS)
    private List<Port> ports;

    public void setAtSea(boolean atSea) {
        this.atSea = atSea;
    }

    public boolean isAtSea() {
        return this.atSea;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getDate() {
        return this.date;
    }

    public void setDay(int day) {
        this.day = day;
    }

    public int getDay() {
        return this.day;
    }

    public void setPorts(List<Port> ports) {
        this.ports = ports;
    }

    public List<Port> getPorts() {
        return this.ports;
    }
}
