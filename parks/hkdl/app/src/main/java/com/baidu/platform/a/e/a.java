package com.baidu.platform.a.e;

import com.baidu.mapapi.search.geocode.GeoCodeOption;
import com.baidu.mapapi.search.geocode.OnGetGeoCoderResultListener;
import com.baidu.mapapi.search.geocode.ReverseGeoCodeOption;
import com.baidu.platform.base.SearchType;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class a extends com.baidu.platform.base.a implements d {
    OnGetGeoCoderResultListener g = null;

    @Override // com.baidu.platform.a.e.d
    public boolean a(GeoCodeOption geoCodeOption) {
        b bVar = new b();
        com.baidu.platform.base.c cVar = new c(geoCodeOption);
        bVar.a(SearchType.GEO_CODER);
        if (geoCodeOption != null) {
            bVar.b(geoCodeOption.getAddress());
        }
        return a(cVar, this.g, bVar);
    }

    @Override // com.baidu.platform.a.e.d
    public boolean a(ReverseGeoCodeOption reverseGeoCodeOption) {
        e eVar = new e();
        f fVar = new f(reverseGeoCodeOption);
        eVar.a(SearchType.REVERSE_GEO_CODER);
        return a(fVar, this.g, eVar);
    }

    @Override // com.baidu.platform.a.e.d
    public void a(OnGetGeoCoderResultListener onGetGeoCoderResultListener) {
        this.c.lock();
        this.g = onGetGeoCoderResultListener;
        this.c.unlock();
    }

    @Override // com.baidu.platform.a.e.d
    public void a() {
        this.c.lock();
        this.g = null;
        this.c.unlock();
    }
}
