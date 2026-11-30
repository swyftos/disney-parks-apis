package com.baidu.platform.a.h;

import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.baidu.mapapi.search.route.TransitRoutePlanOption;
import com.baidu.mapapi.search.route.v2.bus.BusRoutePlanConstant;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class o extends com.baidu.platform.base.c {
    public o(TransitRoutePlanOption transitRoutePlanOption) {
        a(transitRoutePlanOption);
    }

    private void a(TransitRoutePlanOption transitRoutePlanOption) {
        this.d.a("qt", "bus");
        this.d.a("sy", transitRoutePlanOption.mPolicy.getInt() + "");
        this.d.a("ie", "utf-8");
        this.d.a("lrn", "20");
        this.d.a("version", "3");
        this.d.a("rp_format", BodyData.TYPE_JSON);
        this.d.a("rp_filter", "mobile");
        this.d.a("ic_info", "2");
        this.d.a("exptype", "depall");
        this.d.a("sn", a(transitRoutePlanOption.mFrom));
        this.d.a(BusRoutePlanConstant.Language.ENGLISH, a(transitRoutePlanOption.mTo));
        String str = transitRoutePlanOption.mCityName;
        if (str != null) {
            this.d.a("c", str);
        }
        if (TransitRoutePlanOption.TransitPolicy.EBUS_NO_SUBWAY == transitRoutePlanOption.mPolicy) {
            this.d.a("f", "[0,2,4,7,5,8,9,10,11]");
        }
    }

    @Override // com.baidu.platform.base.c
    public String a(com.baidu.platform.domain.c cVar) {
        return cVar.y();
    }
}
