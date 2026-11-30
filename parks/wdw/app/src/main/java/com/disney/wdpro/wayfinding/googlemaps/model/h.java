package com.disney.wdpro.wayfinding.googlemaps.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes30.dex */
public class h implements Serializable {
    private List<a> agencies;

    @SerializedName("name")
    private String name;

    @SerializedName("short_name")
    private String shortName;
    private n vehicle;

    public List<a> a() {
        return this.agencies;
    }

    public n b() {
        return this.vehicle;
    }

    public String getName() {
        return this.name;
    }
}
