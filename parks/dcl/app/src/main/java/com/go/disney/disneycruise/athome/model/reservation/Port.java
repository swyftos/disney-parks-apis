package com.go.disney.disneycruise.athome.model.reservation;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class Port implements Serializable {

    @SerializedName("arrivalTime")
    private String arrivalTime;

    @SerializedName("ashoreTime")
    private String ashoreTime;

    @SerializedName("code")
    private String code;

    @SerializedName("departureTime")
    private String departureTime;

    @SerializedName("media")
    private Media media;

    @SerializedName("name")
    private String name;

    @SerializedName("onboardTime")
    private String onboardTime;

    @SerializedName("order")
    private int order;

    @SerializedName("tendering")
    private boolean tendering;

    public void setArrivalTime(String arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public String getArrivalTime() {
        return this.arrivalTime;
    }

    public void setAshoreTime(String ashoreTime) {
        this.ashoreTime = ashoreTime;
    }

    public String getAshoreTime() {
        return this.ashoreTime;
    }

    public void setOnboardTime(String onboardTime) {
        this.onboardTime = onboardTime;
    }

    public String getOnboardTime() {
        return this.onboardTime;
    }

    public void setDepartureTime(String departureTime) {
        this.departureTime = departureTime;
    }

    public String getDepartureTime() {
        return this.departureTime;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getCode() {
        return this.code;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    public void setOrder(int order) {
        this.order = order;
    }

    public int getOrder() {
        return this.order;
    }

    public void setTendering(boolean tendering) {
        this.tendering = tendering;
    }

    public boolean isTendering() {
        return this.tendering;
    }

    public Media getMedia() {
        return this.media;
    }

    public void setMedia(Media media) {
        this.media = media;
    }
}
