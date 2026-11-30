package com.disney.wdpro.wayfinding.googlemaps.model;

import com.google.common.collect.q1;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes30.dex */
public class g implements Serializable {

    @SerializedName("arrival_time")
    private j arrivalTime;

    @SerializedName("departure_time")
    private j departureTime;
    private d distance;
    private e duration;

    @SerializedName("end_address")
    private String endAddress;

    @SerializedName("end_location")
    private com.disney.wdpro.wayfinding.model.b endLocation;

    @SerializedName("start_address")
    private String startAddress;

    @SerializedName("start_location")
    private com.disney.wdpro.wayfinding.model.b startLocation;
    private List<k> steps;

    public j a() {
        return this.arrivalTime;
    }

    public j b() {
        return this.departureTime;
    }

    public d c() {
        return this.distance;
    }

    public String d() {
        return this.endAddress;
    }

    public com.disney.wdpro.wayfinding.model.b e() {
        return this.endLocation;
    }

    public String f() {
        return this.startAddress;
    }

    public com.disney.wdpro.wayfinding.model.b g() {
        return this.startLocation;
    }

    public List<k> h() {
        if (this.steps == null) {
            this.steps = q1.i();
        }
        return this.steps;
    }
}
