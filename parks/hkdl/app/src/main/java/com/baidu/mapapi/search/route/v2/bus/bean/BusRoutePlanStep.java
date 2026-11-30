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
public class BusRoutePlanStep extends BaseParams implements Serializable {

    @Properties(name = "type")
    private int a;

    @Properties(name = "instruction")
    private String b;

    @Properties(name = "distance")
    private int c;

    @Properties(name = "duration")
    private int d;

    @Properties(name = "start_name")
    private String e;

    @Properties(name = "start_address")
    private String f;

    @Properties(name = "start_location")
    private List<Double> g;

    @Properties(name = "end_name")
    private String h;

    @Properties(name = "end_address")
    private String i;

    @Properties(name = "end_location")
    private List<Double> j;

    @Properties(name = "can_ride")
    private int k;

    @Properties(name = "walk_type")
    private int l;

    @Properties(name = "trans_type")
    private int m;

    @Properties(name = "path")
    private String n;

    @Properties(name = "price")
    private int o;

    @Properties(name = "station")
    private List<BusRoutePlanStepStation> p;

    @Properties(name = "vehicle")
    private BusRoutePlanStepVehicle q;

    @Properties(name = "lower_steps")
    private List<List<BusRoutePlanStep>> r;

    public int getCanRide() {
        return this.k;
    }

    public int getDistance() {
        return this.c;
    }

    public int getDuration() {
        return this.d;
    }

    public String getEndAddress() {
        return this.i;
    }

    public LatLng getEndLocation() {
        List<Double> list = this.j;
        if (list == null || list.size() < 2) {
            return null;
        }
        LatLng latLng = new LatLng(this.j.get(1).doubleValue(), this.j.get(0).doubleValue());
        return SDKInitializer.getCoordType() == CoordType.GCJ02 ? CoordTrans.baiduToGcj(latLng) : latLng;
    }

    public String getEndName() {
        return this.h;
    }

    public String getInstruction() {
        return this.b;
    }

    public List<List<BusRoutePlanStep>> getLowerSteps() {
        return this.r;
    }

    public String getPath() {
        return this.n;
    }

    public int getPrice() {
        return this.o;
    }

    public String getStartAddress() {
        return this.f;
    }

    public LatLng getStartLocation() {
        List<Double> list = this.g;
        if (list == null || list.size() < 2) {
            return null;
        }
        LatLng latLng = new LatLng(this.g.get(1).doubleValue(), this.g.get(0).doubleValue());
        return SDKInitializer.getCoordType() == CoordType.GCJ02 ? CoordTrans.baiduToGcj(latLng) : latLng;
    }

    public String getStartName() {
        return this.e;
    }

    public List<BusRoutePlanStepStation> getStation() {
        return this.p;
    }

    public int getTransType() {
        return this.m;
    }

    public int getType() {
        return this.a;
    }

    public BusRoutePlanStepVehicle getVehicle() {
        return this.q;
    }

    public int getWalkType() {
        return this.l;
    }

    public void setCanRide(int i) {
        this.k = i;
    }

    public void setDistance(int i) {
        this.c = i;
    }

    public void setDuration(int i) {
        this.d = i;
    }

    public void setEndAddress(String str) {
        this.i = str;
    }

    public void setEndLocation(List<Double> list) {
        this.j = list;
    }

    public void setEndName(String str) {
        this.h = str;
    }

    public void setInstruction(String str) {
        this.b = str;
    }

    public void setLowerSteps(List<List<BusRoutePlanStep>> list) {
        this.r = list;
    }

    public void setPath(String str) {
        this.n = str;
    }

    public void setPrice(int i) {
        this.o = i;
    }

    public void setStartAddress(String str) {
        this.f = str;
    }

    public void setStartLocation(List<Double> list) {
        this.g = list;
    }

    public void setStartName(String str) {
        this.e = str;
    }

    public void setStation(List<BusRoutePlanStepStation> list) {
        this.p = list;
    }

    public void setTransType(int i) {
        this.m = i;
    }

    public void setType(int i) {
        this.a = i;
    }

    public void setVehicle(BusRoutePlanStepVehicle busRoutePlanStepVehicle) {
        this.q = busRoutePlanStepVehicle;
    }

    public void setWalkType(int i) {
        this.l = i;
    }
}
