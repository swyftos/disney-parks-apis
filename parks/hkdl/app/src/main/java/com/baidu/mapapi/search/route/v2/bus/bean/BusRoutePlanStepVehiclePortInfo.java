package com.baidu.mapapi.search.route.v2.bus.bean;

import com.baidu.mapapi.http.wrapper.BaseParams;
import com.baidu.mapapi.http.wrapper.annotation.Properties;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.io.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class BusRoutePlanStepVehiclePortInfo extends BaseParams implements Serializable {

    @Properties(name = MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME)
    private String a;

    @Properties(name = "uid")
    private String b;

    @Properties(name = "x")
    private double c;

    @Properties(name = "y")
    private double d;

    public String getName() {
        return this.a;
    }

    public String getUid() {
        return this.b;
    }

    public double getX() {
        return this.c;
    }

    public double getY() {
        return this.d;
    }

    public void setName(String str) {
        this.a = str;
    }

    public void setUid(String str) {
        this.b = str;
    }

    public void setX(double d) {
        this.c = d;
    }

    public void setY(double d) {
        this.d = d;
    }
}
