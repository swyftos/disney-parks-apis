package com.baidu.mapapi.search.route.v2.bus.bean;

import com.baidu.mapapi.http.wrapper.BaseParams;
import com.baidu.mapapi.http.wrapper.annotation.Properties;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class BusRoutePlanTaxi extends BaseParams implements Serializable {

    @Properties(name = "detail")
    private List<BusRoutePlanTaxiDetail> a;

    @Properties(name = "distance")
    private int b;

    @Properties(name = "duration")
    private int c;

    @Properties(name = "remark")
    public String remark;

    public List<BusRoutePlanTaxiDetail> getDetail() {
        return this.a;
    }

    public int getDistance() {
        return this.b;
    }

    public int getDuration() {
        return this.c;
    }

    public String getRemark() {
        return this.remark;
    }

    public void setDetail(List<BusRoutePlanTaxiDetail> list) {
        this.a = list;
    }

    public void setDistance(int i) {
        this.b = i;
    }

    public void setDuration(int i) {
        this.c = i;
    }

    public void setRemark(String str) {
        this.remark = str;
    }
}
