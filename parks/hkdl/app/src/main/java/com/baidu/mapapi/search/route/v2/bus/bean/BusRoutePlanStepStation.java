package com.baidu.mapapi.search.route.v2.bus.bean;

import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.http.wrapper.BaseParams;
import com.baidu.mapapi.http.wrapper.annotation.Properties;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comapi.map.MapController;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class BusRoutePlanStepStation extends BaseParams implements Serializable {

    @Properties(name = "duration")
    private int a;

    @Properties(name = "uid")
    private String b;

    @Properties(name = MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME)
    private String c;

    @Properties(name = "underground")
    private int d;

    @Properties(name = MapController.LOCATION_LAYER_TAG)
    private List<Double> e;

    public int getDuration() {
        return this.a;
    }

    public LatLng getLocation() {
        List<Double> list = this.e;
        if (list == null || list.size() < 2) {
            return null;
        }
        LatLng latLng = new LatLng(this.e.get(1).doubleValue(), this.e.get(0).doubleValue());
        return SDKInitializer.getCoordType() == CoordType.GCJ02 ? CoordTrans.baiduToGcj(latLng) : latLng;
    }

    public String getName() {
        return this.c;
    }

    public String getUid() {
        return this.b;
    }

    public int getUnderground() {
        return this.d;
    }

    public void setDuration(int i) {
        this.a = i;
    }

    public void setLocation(List<Double> list) {
        this.e = list;
    }

    public void setName(String str) {
        this.c = str;
    }

    public void setUid(String str) {
        this.b = str;
    }

    public void setUnderground(int i) {
        this.d = i;
    }
}
