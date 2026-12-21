package com.go.disney.disneycruise.athome.model.myplans;

import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class MyPlans implements Serializable {

    @SerializedName("canViewActivities")
    @Expose
    private boolean canViewActivities;

    @SerializedName("days")
    @Expose
    private List<Day> days = null;

    @SerializedName("embark")
    @Expose
    private Embark embark;

    @SerializedName(AppMeasurementSdk.ConditionalUserProperty.NAME)
    @Expose
    private String name;

    @SerializedName("profiles")
    @Expose
    private Map<String, MyPlansProfile> profiles;

    @SerializedName(OnBoardMetricsAnalyticsConstants.SHIP)
    @Expose
    private Ship ship;

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Embark getEmbark() {
        return this.embark;
    }

    public void setEmbark(Embark embark) {
        this.embark = embark;
    }

    public Ship getShip() {
        return this.ship;
    }

    public void setShip(Ship ship) {
        this.ship = ship;
    }

    public List<Day> getDays() {
        return this.days;
    }

    public void setDays(List<Day> days) {
        this.days = days;
    }

    public Map<String, MyPlansProfile> getProfiles() {
        return this.profiles;
    }

    public void setProfiles(Map<String, MyPlansProfile> profiles) {
        this.profiles = profiles;
    }

    public boolean isCanViewActivities() {
        return this.canViewActivities;
    }

    public void setCanViewActivities(boolean canViewActivities) {
        this.canViewActivities = canViewActivities;
    }
}
