package com.go.disney.disneycruise.athome.model.myplans;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class Port implements RecyclerViewType, Serializable {
    private BookingCapabilities bookingCapabilities;
    private String date;

    @SerializedName("events")
    @Expose
    private List<Event> events = null;
    private int getAddPlanVisibility;
    private int myPlansLabel;

    @SerializedName(AppMeasurementSdk.ConditionalUserProperty.NAME)
    @Expose
    private String name;
    private String portCode;
    private String shipCode;
    private int viewType;

    public void setViewType(int viewType) {
        this.viewType = viewType;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Event> getEvents() {
        return this.events;
    }

    public void setEvents(List<Event> events) {
        this.events = events;
    }

    public int getGetAddPlanVisibility() {
        return this.getAddPlanVisibility;
    }

    public void setGetAddPlanVisibility(int getAddPlanVisibility) {
        this.getAddPlanVisibility = getAddPlanVisibility;
    }

    public int getMyPlansLabel() {
        return this.myPlansLabel;
    }

    public void setTextMyPlans(int myPlansLabel) {
        this.myPlansLabel = myPlansLabel;
    }

    public int getViewType() {
        return this.viewType;
    }

    public BookingCapabilities getBookingCapabilities() {
        return this.bookingCapabilities;
    }

    public void setBookingCapabilities(BookingCapabilities bookingCapabilities) {
        this.bookingCapabilities = bookingCapabilities;
    }

    public String getDate() {
        return this.date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getShipCode() {
        String str = this.shipCode;
        return str != null ? str : "";
    }

    public void setShipCode(String shipCode) {
        this.shipCode = shipCode;
    }

    public String getPortCode() {
        String str = this.portCode;
        return str != null ? str : "";
    }

    public void setPortCode(String portCode) {
        this.portCode = portCode;
    }
}
