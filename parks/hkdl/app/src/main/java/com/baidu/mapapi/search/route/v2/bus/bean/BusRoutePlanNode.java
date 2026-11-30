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
public class BusRoutePlanNode extends BaseParams implements Serializable {

    @Properties(name = MapController.LOCATION_LAYER_TAG)
    private List<Double> a;

    @Properties(name = MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME)
    private String b;

    @Properties(name = "city_name")
    private String c;

    @Properties(name = "city_id")
    private int d;

    @Properties(name = "station_list")
    private List<BusRoutePlanStation> e;

    public int getCityId() {
        return this.d;
    }

    public String getCityName() {
        return this.c;
    }

    public LatLng getLocation() {
        if (this.a.size() < 2) {
            return null;
        }
        LatLng latLng = new LatLng(this.a.get(1).doubleValue(), this.a.get(0).doubleValue());
        return SDKInitializer.getCoordType() == CoordType.GCJ02 ? CoordTrans.baiduToGcj(latLng) : latLng;
    }

    public String getName() {
        return this.b;
    }

    public List<BusRoutePlanStation> getStationList() {
        return this.e;
    }

    public void setCityId(int i) {
        this.d = i;
    }

    public void setCityName(String str) {
        this.c = str;
    }

    public void setLocation(List<Double> list) {
        this.a = list;
    }

    public void setName(String str) {
        this.b = str;
    }

    public void setStationList(List<BusRoutePlanStation> list) {
        this.e = list;
    }
}
