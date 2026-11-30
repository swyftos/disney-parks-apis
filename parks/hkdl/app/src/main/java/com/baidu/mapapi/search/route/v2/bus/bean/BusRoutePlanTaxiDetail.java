package com.baidu.mapapi.search.route.v2.bus.bean;

import com.baidu.mapapi.http.wrapper.BaseParams;
import com.baidu.mapapi.http.wrapper.annotation.Properties;
import java.io.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class BusRoutePlanTaxiDetail extends BaseParams implements Serializable {

    @Properties(name = "desc")
    private String a;

    @Properties(name = "km_price")
    private String b;

    @Properties(name = "start_price")
    private String c;

    @Properties(name = "total_price")
    private String d;

    public String getDesc() {
        return this.a;
    }

    public String getKmPrice() {
        return this.b;
    }

    public String getStartPrice() {
        return this.c;
    }

    public String getTotalPrice() {
        return this.d;
    }

    public void setDesc(String str) {
        this.a = str;
    }

    public void setKmPrice(String str) {
        this.b = str;
    }

    public void setStartPrice(String str) {
        this.c = str;
    }

    public void setTotalPrice(String str) {
        this.d = str;
    }
}
