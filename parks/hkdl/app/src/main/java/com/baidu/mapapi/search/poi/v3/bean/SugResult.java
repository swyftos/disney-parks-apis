package com.baidu.mapapi.search.poi.v3.bean;

import com.baidu.mapapi.http.wrapper.BaseParams;
import com.baidu.mapapi.http.wrapper.annotation.Properties;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comjni.util.AppMD5;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comapi.map.MapController;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class SugResult extends BaseParams {

    @Properties(desc = "poi名称", name = MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME)
    private String a;

    @Properties(desc = "poi经纬度坐标", name = MapController.LOCATION_LAYER_TAG)
    private String b;

    @Properties(desc = "poi的唯一标示", name = "uid")
    private String c;

    @Properties(desc = "poi所属省份", name = "province")
    private String d;

    @Properties(desc = "poi所属城市", name = "city")
    private String e;

    @Properties(name = "district")
    private String f;

    @Properties(desc = "poi所属乡镇街道", name = "town")
    private String g;

    @Properties(desc = "poi所属乡镇街道编码", name = "town_code")
    private int h;

    @Properties(desc = "poi所属区域代码", name = "adcode")
    private int i;

    @Properties(desc = "poi所在地址", name = "address")
    private String j;

    @Properties(desc = "poi分类标签", name = "tag")
    private String k;

    @Properties(desc = "poi子点", name = "children")
    private List<ChildrenPoi> l;

    public int getAdcode() {
        return this.i;
    }

    public String getAddress() {
        return this.j;
    }

    public List<ChildrenPoi> getChildren() {
        return this.l;
    }

    public String getCity() {
        return this.e;
    }

    public String getDistrict() {
        return this.f;
    }

    public LatLng getLocation() {
        String strDecodeCoordHash = AppMD5.decodeCoordHash(this.b);
        if (strDecodeCoordHash.isEmpty()) {
            return null;
        }
        String[] strArrSplit = strDecodeCoordHash.split(",");
        return new LatLng(Double.parseDouble(strArrSplit[1]), Double.parseDouble(strArrSplit[0]));
    }

    public String getName() {
        return this.a;
    }

    public String getProvince() {
        return this.d;
    }

    public String getTag() {
        return this.k;
    }

    public String getTown() {
        return this.g;
    }

    public int getTownCode() {
        return this.h;
    }

    public String getUid() {
        return this.c;
    }

    public void setAdcode(int i) {
        this.i = i;
    }

    public void setAddress(String str) {
        this.j = str;
    }

    public void setChildren(List<ChildrenPoi> list) {
        this.l = list;
    }

    public void setCity(String str) {
        this.e = str;
    }

    public void setDistrict(String str) {
        this.f = str;
    }

    public void setLocation(LatLng latLng) {
        if (latLng != null) {
            this.b = AppMD5.encodeCoordHash(latLng.longitude, latLng.latitude);
        }
    }

    public void setName(String str) {
        this.a = str;
    }

    public void setProvince(String str) {
        this.d = str;
    }

    public void setTag(String str) {
        this.k = str;
    }

    public void setTown(String str) {
        this.g = str;
    }

    public void setTownCode(int i) {
        this.h = i;
    }

    public void setUid(String str) {
        this.c = str;
    }
}
