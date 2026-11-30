package com.baidu.mapapi.search.route.v2.bus.bean;

import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.http.wrapper.BaseParams;
import com.baidu.mapapi.http.wrapper.annotation.Properties;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class BusRoutePlanStation extends BaseParams implements Serializable {

    @Properties(name = "fuzzy")
    private String a;

    @Properties(name = "station_name")
    private String b;

    @Properties(name = "station_location")
    private List<Double> c;

    @Properties(name = "station_uid")
    private String d;

    @Properties(name = "type")
    private int e;

    public String getFuzzy() {
        return this.a;
    }

    public LatLng getStationLocation() {
        List<Double> list = this.c;
        if (list == null || list.size() < 2) {
            return null;
        }
        LatLng latLng = new LatLng(this.c.get(1).doubleValue(), this.c.get(0).doubleValue());
        return SDKInitializer.getCoordType() == CoordType.GCJ02 ? CoordTrans.baiduToGcj(latLng) : latLng;
    }

    public String getStationName() {
        return this.b;
    }

    public String getStationUid() {
        return this.d;
    }

    public int getType() {
        return this.e;
    }

    public void setFuzzy(String str) {
        this.a = str;
    }

    public void setStationLocation(List<Double> list) {
        this.c = list;
    }

    public void setStationName(String str) {
        this.b = str;
    }

    public void setStationUid(String str) {
        this.d = str;
    }

    public void setType(int i) {
        this.e = i;
    }
}
