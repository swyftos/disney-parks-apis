package com.baidu.mapapi.search.route.v2.bus.bean;

import com.baidu.mapapi.http.wrapper.BaseParams;
import com.baidu.mapapi.http.wrapper.annotation.Properties;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class BusRoutePlanRoute extends BaseParams implements Serializable {

    @Properties(name = "legs")
    private List<BusRoutePlanLegs> a;

    public List<BusRoutePlanLegs> getLegs() {
        return this.a;
    }

    public void setLegs(List<BusRoutePlanLegs> list) {
        this.a = list;
    }
}
