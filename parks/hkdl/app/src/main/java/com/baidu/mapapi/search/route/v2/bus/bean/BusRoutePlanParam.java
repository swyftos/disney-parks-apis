package com.baidu.mapapi.search.route.v2.bus.bean;

import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.http.wrapper.BaseParams;
import com.baidu.mapapi.http.wrapper.annotation.Properties;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.route.v2.bus.BusRoutePlanOption;
import com.baidu.mapauto.auth.net.a;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.platform.comapi.location.CoordinateType;
import java.io.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class BusRoutePlanParam extends BaseParams implements Serializable {

    @Properties(desc = "起点坐标", name = "origin", require = a.c)
    private String a;

    @Properties(desc = "终点坐标", name = "destination", require = a.c)
    private String b;

    @Properties(desc = "起点POI的uid", name = "origin_uid")
    private String c;

    @Properties(desc = "终点POI的uid", name = "destination_uid")
    private String d;

    @Properties(desc = "开发者密钥", name = "token")
    private String e;

    @Properties(desc = "用户的权限签名，当AK设置为SN校验时，该参数必填SN计算方法", name = "sign")
    private String f;

    @Properties(desc = "时间戳，与SN配合使用", name = "timestamp")
    private Long g;

    @Properties(desc = "城市内路线偏好", name = "urban_route_prefer")
    private Integer h;

    @Properties(desc = "跨城路线偏好", name = "intercity_route_prefer")
    private Integer i;

    @Properties(desc = "跨城交通方式偏好", name = "intercity_vehicle_prefer")
    private Integer j;

    @Properties(desc = "输入坐标类型", name = "in_coordtype")
    private String k;

    @Properties(desc = "输出坐标类型", name = "ret_coordtype")
    private String l;

    @Properties(desc = "出发日期", name = "departure_date")
    private String m;

    @Properties(desc = "出发时间区间", name = "departure_time")
    private String n;

    @Properties(desc = "返回字体的语言", name = "language")
    private String o;

    @Properties(name = "page_size")
    private int p = 10;

    @Properties(name = "page_num")
    private int q = 1;

    public void apply(BusRoutePlanOption busRoutePlanOption) {
        if (busRoutePlanOption == null) {
            return;
        }
        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
            LatLng latLngGcjToBaidu = CoordTrans.gcjToBaidu(busRoutePlanOption.getOrigin());
            LatLng latLngGcjToBaidu2 = CoordTrans.gcjToBaidu(busRoutePlanOption.getDestination());
            this.a = latLngGcjToBaidu.latitude + "," + latLngGcjToBaidu.longitude;
            this.b = latLngGcjToBaidu2.latitude + "," + latLngGcjToBaidu2.longitude;
        } else {
            this.a = busRoutePlanOption.getOrigin().latitude + "," + busRoutePlanOption.getOrigin().longitude;
            this.b = busRoutePlanOption.getDestination().latitude + "," + busRoutePlanOption.getDestination().longitude;
        }
        this.c = busRoutePlanOption.getOriginUid();
        this.d = busRoutePlanOption.getDestinationUid();
        this.h = busRoutePlanOption.getUrbanRoutePrefer();
        this.i = busRoutePlanOption.getIntercityRoutePrefer();
        this.j = busRoutePlanOption.getIntercityVehiclePrefer();
        this.k = CoordinateType.BD09LL;
        this.l = CoordinateType.BD09LL;
        this.m = busRoutePlanOption.getDepartureDate();
        this.n = busRoutePlanOption.getDepartureTime();
        this.o = busRoutePlanOption.getLanguage();
        this.p = busRoutePlanOption.getPageSize();
        this.q = busRoutePlanOption.getPageNum();
        if (this.p == 0) {
            this.q = 10;
        }
        if (this.q == 0) {
            this.q = 1;
        }
    }

    public String getDepartureDate() {
        return this.m;
    }

    public String getDepartureTime() {
        return this.n;
    }

    public String getDestination() {
        return this.b;
    }

    public String getDestinationUid() {
        return this.d;
    }

    public String getInCoordType() {
        return this.k;
    }

    public Integer getIntercityRoutePrefer() {
        return this.i;
    }

    public Integer getIntercityVehiclePrefer() {
        return this.j;
    }

    public String getLanguage() {
        return this.o;
    }

    public String getOrigin() {
        return this.a;
    }

    public String getOriginUid() {
        return this.c;
    }

    public int getPageNum() {
        return this.q;
    }

    public int getPageSize() {
        return this.p;
    }

    public String getRetCoordType() {
        return this.l;
    }

    public String getSign() {
        return this.f;
    }

    public Long getTimestamp() {
        return this.g;
    }

    public String getToken() {
        return this.e;
    }

    public Integer getUrbanRoutePrefer() {
        return this.h;
    }

    public void setDepartureDate(String str) {
        this.m = str;
    }

    public void setDepartureTime(String str) {
        this.n = str;
    }

    public void setDestination(String str) {
        this.b = str;
    }

    public void setDestinationUid(String str) {
        this.d = str;
    }

    public void setInCoordType(String str) {
        this.k = str;
    }

    public void setIntercityRoutePrefer(Integer num) {
        this.i = num;
    }

    public void setIntercityVehiclePrefer(Integer num) {
        this.j = num;
    }

    public void setLanguage(String str) {
        this.o = str;
    }

    public void setOrigin(String str) {
        this.a = str;
    }

    public void setOriginUid(String str) {
        this.c = str;
    }

    public void setPageNum(int i) {
        this.q = i;
    }

    public void setPageSize(int i) {
        this.p = i;
    }

    public void setRetCoordType(String str) {
        this.l = str;
    }

    public void setSign(String str) {
        this.f = str;
    }

    public void setTimestamp(Long l) {
        this.g = l;
    }

    public void setToken(String str) {
        this.e = str;
    }

    public void setUrbanRoutePrefer(Integer num) {
        this.h = num;
    }
}
