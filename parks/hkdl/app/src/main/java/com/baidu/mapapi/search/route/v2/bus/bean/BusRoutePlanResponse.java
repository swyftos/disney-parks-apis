package com.baidu.mapapi.search.route.v2.bus.bean;

import com.baidu.mapapi.http.wrapper.BaseParams;
import com.baidu.mapapi.http.wrapper.annotation.Properties;
import java.io.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class BusRoutePlanResponse extends BaseParams implements Serializable {

    @Properties(name = "status")
    private int a;

    @Properties(name = "message")
    private String b;

    @Properties(name = "result")
    private BusRoutePlanResult c;

    public String getMessage() {
        return this.b;
    }

    public BusRoutePlanResult getResult() {
        return this.c;
    }

    public int getStatus() {
        return this.a;
    }

    public void setMessage(String str) {
        this.b = str;
    }

    public void setResult(BusRoutePlanResult busRoutePlanResult) {
        this.c = busRoutePlanResult;
    }

    public void setStatus(int i) {
        this.a = i;
    }
}
