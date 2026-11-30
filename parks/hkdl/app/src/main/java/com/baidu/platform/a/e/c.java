package com.baidu.platform.a.e;

import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.baidu.mapapi.search.geocode.GeoCodeOption;
import com.baidu.platform.comapi.location.CoordinateType;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class c extends com.baidu.platform.base.c {
    public c(GeoCodeOption geoCodeOption) {
        a(geoCodeOption);
    }

    private void a(GeoCodeOption geoCodeOption) {
        this.d.a("city", geoCodeOption.mCity);
        this.d.a("address", geoCodeOption.mAddress);
        this.d.a("output", BodyData.TYPE_JSON);
        this.d.a("ret_coordtype", CoordinateType.BD09LL);
        this.d.a("from", "android_map_sdk");
    }

    @Override // com.baidu.platform.base.c
    public String a(com.baidu.platform.domain.c cVar) {
        return cVar.e();
    }
}
