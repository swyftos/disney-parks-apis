package com.baidu.mapapi.navi;

import com.baidu.mapapi.model.LatLng;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class WayPointInfo {
    private String a;
    private LatLng b;

    public LatLng getLatLng() {
        return this.b;
    }

    public String getWayPointName() {
        return this.a;
    }

    public WayPointInfo setLatLng(LatLng latLng) {
        if (latLng == null) {
            throw new IllegalStateException("BDMapSDKException: The latitude and longitude of the waypoint cannot be null");
        }
        this.b = latLng;
        return this;
    }

    public WayPointInfo setWayPointName(String str) {
        this.a = str;
        return this;
    }
}
