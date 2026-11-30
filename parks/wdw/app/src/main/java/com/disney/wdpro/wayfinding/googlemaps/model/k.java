package com.disney.wdpro.wayfinding.googlemaps.model;

import com.google.common.collect.q1;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes30.dex */
public class k implements Serializable {
    private d distance;
    private e duration;

    @SerializedName("end_location")
    private com.disney.wdpro.wayfinding.model.b endLocation;

    @SerializedName("html_instructions")
    private String htmlInstructions;
    private String maneuver;
    private f polyline = new f();

    @SerializedName("start_location")
    private com.disney.wdpro.wayfinding.model.b startLocation;
    private List<k> steps;

    @SerializedName("transit_details")
    private l transitDetails;

    @SerializedName("travel_mode")
    private String travelMode;

    public d a() {
        return this.distance;
    }

    public e b() {
        return this.duration;
    }

    public com.disney.wdpro.wayfinding.model.b c() {
        return this.endLocation;
    }

    public String d() {
        return this.htmlInstructions;
    }

    public String e() {
        return this.maneuver;
    }

    public String f() {
        return this.polyline.points;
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

    public l i() {
        return this.transitDetails;
    }
}
