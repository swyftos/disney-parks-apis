package com.baidu.mapapi.search.route;

import com.baidu.mapapi.model.LatLng;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class IndoorPlanNode {
    private LatLng a;
    private String b;

    public IndoorPlanNode(LatLng latLng, String str) {
        this.a = latLng;
        this.b = str;
    }

    public String getFloor() {
        return this.b;
    }

    public LatLng getLocation() {
        return this.a;
    }
}
