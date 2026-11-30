package com.baidu.mapapi.map.entity;

import com.baidu.mapapi.model.LatLng;
import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class BackgroundNaviEntity {
    private ArrayList<LatLng> a;

    public ArrayList<LatLng> getRouteShapePoints() {
        return this.a;
    }

    public void setRouteShapePoints(ArrayList<LatLng> arrayList) {
        this.a = arrayList;
    }
}
