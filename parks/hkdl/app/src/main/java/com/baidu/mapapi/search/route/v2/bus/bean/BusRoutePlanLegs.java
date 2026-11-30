package com.baidu.mapapi.search.route.v2.bus.bean;

import com.baidu.mapapi.http.wrapper.BaseParams;
import com.baidu.mapapi.http.wrapper.annotation.Properties;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class BusRoutePlanLegs extends BaseParams implements Serializable {

    @Properties(name = "arrive_time")
    private String a;

    @Properties(name = "depart_time")
    private String b;

    @Properties(name = "distance")
    private int c;

    @Properties(name = "duration")
    private int d;

    @Properties(name = "plan_type")
    private int e;

    @Properties(name = "plan_status")
    private int f;

    @Properties(name = "jam_distance")
    private int g;

    @Properties(name = "jam_text")
    private String h;

    @Properties(name = "price")
    private int i;

    @Properties(name = "steps")
    private List<List<BusRoutePlanStep>> j;

    public String getArriveTime() {
        return this.a;
    }

    public String getDepartTime() {
        return this.b;
    }

    public int getDistance() {
        return this.c;
    }

    public int getDuration() {
        return this.d;
    }

    public int getJamDistance() {
        return this.g;
    }

    public String getJamText() {
        return this.h;
    }

    public int getPlanStatus() {
        return this.f;
    }

    public int getPlanType() {
        return this.e;
    }

    public int getPrice() {
        return this.i;
    }

    public List<List<BusRoutePlanStep>> getSteps() {
        return this.j;
    }

    public void setArriveTime(String str) {
        this.a = str;
    }

    public void setDepartTime(String str) {
        this.b = str;
    }

    public void setDistance(int i) {
        this.c = i;
    }

    public void setDuration(int i) {
        this.d = i;
    }

    public void setJamDistance(int i) {
        this.g = i;
    }

    public void setJamText(String str) {
        this.h = str;
    }

    public void setPlanStatus(int i) {
        this.f = i;
    }

    public void setPlanType(int i) {
        this.e = i;
    }

    public void setPrice(int i) {
        this.i = i;
    }

    public void setSteps(List<List<BusRoutePlanStep>> list) {
        this.j = list;
    }
}
