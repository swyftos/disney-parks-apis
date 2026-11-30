package com.disney.wdpro.wayfinding.googlemaps.model;

import com.google.common.collect.q1;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes30.dex */
public class c implements Serializable {

    @SerializedName("geocoded_waypoints")
    private List<Object> geocodedWaypoints;
    private List<i> routes;
    private String status;

    public List<i> a() {
        if (this.routes == null) {
            this.routes = q1.i();
        }
        return this.routes;
    }

    public String getStatus() {
        return this.status;
    }
}
