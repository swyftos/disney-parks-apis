package com.disney.wdpro.wayfinding.googlemaps.model;

import com.google.common.collect.q1;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes30.dex */
public class i implements Serializable {
    private b bounds;
    private String copyrights;
    private List<g> legs;

    @SerializedName("overview_polyline")
    private f overviewPolyline;
    private i r;
    private String summary;

    public b a() {
        return this.bounds;
    }

    public String b() {
        return this.copyrights;
    }

    public List<g> c() {
        if (this.legs == null) {
            this.legs = q1.i();
        }
        return this.legs;
    }

    public String d() {
        return this.overviewPolyline.points;
    }

    public String e() {
        return this.summary;
    }
}
