package com.baidu.mapapi.search.poi.v3.bean;

import com.baidu.mapapi.http.wrapper.BaseParams;
import com.baidu.mapapi.http.wrapper.annotation.Properties;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comjni.util.AppMD5;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comapi.map.MapController;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class ChildrenPoi extends BaseParams {

    @Properties(desc = "poi子点ID", name = "uid")
    private String a;

    @Properties(desc = "poi子点简称", name = "show_name")
    private String b;

    @Properties(desc = "poi子点全称", name = MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME)
    private String c;

    @Properties(desc = "poi子点分类标签", name = "classified_poi_tag")
    private String d;

    @Properties(desc = "poi子点坐标", name = MapController.LOCATION_LAYER_TAG)
    private String e;

    @Properties(desc = "poi子点地址", name = "address")
    private String f;

    public String getAddress() {
        return this.f;
    }

    public String getClassifiedPoiTag() {
        return this.d;
    }

    public LatLng getLocation() {
        String strDecodeCoordHash = AppMD5.decodeCoordHash(this.e);
        if (strDecodeCoordHash.isEmpty()) {
            return null;
        }
        String[] strArrSplit = strDecodeCoordHash.split(",");
        return new LatLng(Double.parseDouble(strArrSplit[1]), Double.parseDouble(strArrSplit[0]));
    }

    public String getName() {
        return this.c;
    }

    public String getShowName() {
        return this.b;
    }

    public String getUid() {
        return this.a;
    }

    public void setAddress(String str) {
        this.f = str;
    }

    public void setClassifiedPoiTag(String str) {
        this.d = str;
    }

    public void setLocation(LatLng latLng) {
        if (latLng != null) {
            this.e = AppMD5.encodeCoordHash(latLng.longitude, latLng.latitude);
        }
    }

    public void setName(String str) {
        this.c = str;
    }

    public void setShowName(String str) {
        this.b = str;
    }

    public void setUid(String str) {
        this.a = str;
    }
}
