package com.baidu.mapapi.search.route.v2;

import com.baidu.mapapi.search.route.v2.bus.BusRoutePlanOption;
import com.baidu.mapapi.search.route.v2.bus.bean.BusRoutePlanResult;
import com.baidu.platform.c.a;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface IRoutePlanSearch {
    static IRoutePlanSearch getInstance() {
        return a.a();
    }

    void masstransitSearch(BusRoutePlanOption busRoutePlanOption, RoutePlanResultCallback<BusRoutePlanResult> routePlanResultCallback);
}
