package com.baidu.mapapi.search.route.v2.bus;

import com.baidu.mapapi.model.LatLng;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class BusRoutePlanOption {
    private LatLng a;
    private LatLng b;
    private String c;
    private String d;
    private Integer e;
    private Integer f;
    private Integer g;
    private String h;
    private String i;
    private String j;
    private int k = 10;
    private int l = 1;

    public String getDepartureDate() {
        return this.h;
    }

    public String getDepartureTime() {
        return this.i;
    }

    public LatLng getDestination() {
        return this.b;
    }

    public String getDestinationUid() {
        return this.d;
    }

    public Integer getIntercityRoutePrefer() {
        return this.f;
    }

    public Integer getIntercityVehiclePrefer() {
        return this.g;
    }

    public String getLanguage() {
        return this.j;
    }

    public LatLng getOrigin() {
        return this.a;
    }

    public String getOriginUid() {
        return this.c;
    }

    public int getPageNum() {
        return this.l;
    }

    public int getPageSize() {
        return this.k;
    }

    public Integer getUrbanRoutePrefer() {
        return this.e;
    }

    public BusRoutePlanOption setDepartureDate(String str) {
        this.h = str;
        return this;
    }

    public BusRoutePlanOption setDepartureTime(String str) {
        this.i = str;
        return this;
    }

    public BusRoutePlanOption setDestination(LatLng latLng) {
        this.b = latLng;
        return this;
    }

    public BusRoutePlanOption setDestinationUid(String str) {
        this.d = str;
        return this;
    }

    public BusRoutePlanOption setIntercityRoutePrefer(Integer num) {
        this.f = num;
        return this;
    }

    public BusRoutePlanOption setIntercityVehiclePrefer(Integer num) {
        this.g = num;
        return this;
    }

    public BusRoutePlanOption setLanguage(String str) {
        this.j = str;
        return this;
    }

    public BusRoutePlanOption setOrigin(LatLng latLng) {
        this.a = latLng;
        return this;
    }

    public BusRoutePlanOption setOriginUid(String str) {
        this.c = str;
        return this;
    }

    public BusRoutePlanOption setPageNum(int i) {
        this.l = i;
        return this;
    }

    public BusRoutePlanOption setPageSize(int i) {
        this.k = i;
        return this;
    }

    public BusRoutePlanOption setUrbanRoutePrefer(Integer num) {
        this.e = num;
        return this;
    }
}
