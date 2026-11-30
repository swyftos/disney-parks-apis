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
public class BusRoutePlanStepVehicleLineStation extends BaseParams implements Serializable {

    @Properties(name = MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME)
    private String a;

    @Properties(name = "start_time")
    private String b;

    @Properties(name = MapController.LOCATION_LAYER_TAG)
    private List<Double> c;

    public LatLng getLocation() {
        List<Double> list = this.c;
        if (list == null || list.size() < 2) {
            return null;
        }
        LatLng latLng = new LatLng(this.c.get(1).doubleValue(), this.c.get(0).doubleValue());
        return SDKInitializer.getCoordType() == CoordType.GCJ02 ? CoordTrans.baiduToGcj(latLng) : latLng;
    }

    public String getName() {
        return this.a;
    }

    public String getStartTime() {
        return this.b;
    }

    public void setLocation(List<Double> list) {
        this.c = list;
    }

    public void setName(String str) {
        this.a = str;
    }

    public void setStartTime(String str) {
        this.b = str;
    }
}
