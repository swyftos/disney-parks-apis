package com.baidu.mapapi.search.route.v2.bus.bean;

import com.baidu.mapapi.http.wrapper.BaseParams;
import com.baidu.mapapi.http.wrapper.annotation.Properties;
import java.io.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class BusRoutePlanWalk extends BaseParams implements Serializable {

    @Properties(name = "is_better")
    private int a;

    public int getIsBetter() {
        return this.a;
    }

    public void setIsBetter(int i) {
        this.a = i;
    }
}
