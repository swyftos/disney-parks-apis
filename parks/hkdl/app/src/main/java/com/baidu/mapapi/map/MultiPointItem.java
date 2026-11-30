package com.baidu.mapapi.map;

import com.baidu.mapapi.model.LatLng;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class MultiPointItem {
    private LatLng a;
    private String b;

    public MultiPointItem(LatLng latLng) {
        if (latLng == null) {
            throw new IllegalArgumentException("BDMapSDKException: MultiPointItem point can not be null");
        }
        this.a = latLng;
    }

    public LatLng getPoint() {
        return this.a;
    }

    public String getTitle() {
        return this.b;
    }

    public void setTitle(String str) {
        this.b = str;
    }
}
