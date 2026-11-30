package com.baidu.mapapi.search.route.v2.bus.bean;

import com.baidu.mapapi.http.wrapper.BaseParams;
import com.baidu.mapapi.http.wrapper.annotation.Properties;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class BusRoutePlanResult extends BaseParams implements Serializable {

    @Properties(name = "result_type")
    private int a;

    @Properties(name = "total")
    private int b;

    @Properties(name = "origin")
    private BusRoutePlanNode c;

    @Properties(name = "destination")
    private BusRoutePlanNode d;

    @Properties(name = "routes")
    private List<BusRoutePlanRoute> e;

    @Properties(name = "taxi")
    private BusRoutePlanTaxi f;

    @Properties(name = "walk")
    private BusRoutePlanWalk g;

    public BusRoutePlanNode getDestination() {
        return this.d;
    }

    public BusRoutePlanNode getOrigin() {
        return this.c;
    }

    public int getResultType() {
        return this.a;
    }

    public List<BusRoutePlanRoute> getRoutes() {
        return this.e;
    }

    public BusRoutePlanTaxi getTaxi() {
        return this.f;
    }

    public int getTotal() {
        return this.b;
    }

    public BusRoutePlanWalk getWalk() {
        return this.g;
    }

    public void setDestination(BusRoutePlanNode busRoutePlanNode) {
        this.d = busRoutePlanNode;
    }

    public void setOrigin(BusRoutePlanNode busRoutePlanNode) {
        this.c = busRoutePlanNode;
    }

    public void setResultType(int i) {
        this.a = i;
    }

    public void setRoutes(List<BusRoutePlanRoute> list) {
        this.e = list;
    }

    public void setTaxi(BusRoutePlanTaxi busRoutePlanTaxi) {
        this.f = busRoutePlanTaxi;
    }

    public void setTotal(int i) {
        this.b = i;
    }

    public void setWalk(BusRoutePlanWalk busRoutePlanWalk) {
        this.g = busRoutePlanWalk;
    }
}
