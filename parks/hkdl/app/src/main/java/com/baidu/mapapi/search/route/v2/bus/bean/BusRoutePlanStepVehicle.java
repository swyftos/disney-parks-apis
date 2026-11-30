package com.baidu.mapapi.search.route.v2.bus.bean;

import com.baidu.mapapi.http.wrapper.BaseParams;
import com.baidu.mapapi.http.wrapper.annotation.Properties;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class BusRoutePlanStepVehicle extends BaseParams implements Serializable {

    @Properties(name = MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME)
    private String a;

    @Properties(name = "alias_name")
    private String b;

    @Properties(name = "type")
    private int c;

    @Properties(name = "uid")
    private String d;

    @Properties(name = "start_uid")
    private String e;

    @Properties(name = "end_uid")
    private String f;

    @Properties(name = "direct_text")
    private String g;

    @Properties(name = "entrance_port")
    private BusRoutePlanStepVehiclePortInfo h;

    @Properties(name = "exit_port")
    private BusRoutePlanStepVehiclePortInfo i;

    @Properties(name = "convient_door_info")
    private List<String> j;

    @Properties(name = "side_door_desc")
    private String k;

    @Properties(name = "side_door_type")
    private int l;

    @Properties(name = "start_name")
    private String m;

    @Properties(name = "end_name")
    private String n;

    @Properties(name = "start_time")
    private String o;

    @Properties(name = "end_time")
    private String p;

    @Properties(name = "stop_num")
    private int q;

    @Properties(name = "start_city_name")
    private String r;

    @Properties(name = "end_city_name")
    private String s;

    @Properties(name = "line_stations")
    private List<BusRoutePlanStepVehicleLineStation> t;

    public String getAliasName() {
        return this.b;
    }

    public List<String> getConvientDoorInfo() {
        return this.j;
    }

    public String getDirectText() {
        return this.g;
    }

    public String getEndName() {
        return this.n;
    }

    public String getEndTime() {
        return this.p;
    }

    public String getEndUid() {
        return this.f;
    }

    public String getEnd_city_name() {
        return this.s;
    }

    public BusRoutePlanStepVehiclePortInfo getEntrancePort() {
        return this.h;
    }

    public BusRoutePlanStepVehiclePortInfo getExitPort() {
        return this.i;
    }

    public List<BusRoutePlanStepVehicleLineStation> getLineStations() {
        return this.t;
    }

    public String getName() {
        return this.a;
    }

    public String getSideDoorDesc() {
        return this.k;
    }

    public int getSideDoorType() {
        return this.l;
    }

    public String getStartCityName() {
        return this.r;
    }

    public String getStartName() {
        return this.m;
    }

    public String getStartTime() {
        return this.o;
    }

    public String getStartUid() {
        return this.e;
    }

    public int getStopNum() {
        return this.q;
    }

    public int getType() {
        return this.c;
    }

    public String getUid() {
        return this.d;
    }

    public void setAliasName(String str) {
        this.b = str;
    }

    public void setConvientDoorInfo(List<String> list) {
        this.j = list;
    }

    public void setDirectText(String str) {
        this.g = str;
    }

    public void setEndName(String str) {
        this.n = str;
    }

    public void setEndTime(String str) {
        this.p = str;
    }

    public void setEndUid(String str) {
        this.f = str;
    }

    public void setEnd_city_name(String str) {
        this.s = str;
    }

    public void setEntrancePort(BusRoutePlanStepVehiclePortInfo busRoutePlanStepVehiclePortInfo) {
        this.h = busRoutePlanStepVehiclePortInfo;
    }

    public void setExitPort(BusRoutePlanStepVehiclePortInfo busRoutePlanStepVehiclePortInfo) {
        this.i = busRoutePlanStepVehiclePortInfo;
    }

    public void setLineStations(List<BusRoutePlanStepVehicleLineStation> list) {
        this.t = list;
    }

    public void setName(String str) {
        this.a = str;
    }

    public void setSideDoorDesc(String str) {
        this.k = str;
    }

    public void setSideDoorType(int i) {
        this.l = i;
    }

    public void setStartCityName(String str) {
        this.r = str;
    }

    public void setStartName(String str) {
        this.m = str;
    }

    public void setStartTime(String str) {
        this.o = str;
    }

    public void setStartUid(String str) {
        this.e = str;
    }

    public void setStopNum(int i) {
        this.q = i;
    }

    public void setType(int i) {
        this.c = i;
    }

    public void setUid(String str) {
        this.d = str;
    }
}
