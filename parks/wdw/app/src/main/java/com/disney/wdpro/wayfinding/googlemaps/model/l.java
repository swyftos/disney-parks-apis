package com.disney.wdpro.wayfinding.googlemaps.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: classes30.dex */
public class l implements Serializable {

    @SerializedName("arrival_stop")
    private m arrivalStop;

    @SerializedName("arrival_time")
    private j arrivalTime;

    @SerializedName("departure_stop")
    private m departureStop;

    @SerializedName("departure_time")
    private j departureTime;
    private String headsign;
    private h line;
    private long num_stops;

    public m a() {
        return this.arrivalStop;
    }

    public m b() {
        return this.departureStop;
    }

    public h c() {
        return this.line;
    }
}
