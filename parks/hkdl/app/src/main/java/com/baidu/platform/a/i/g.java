package com.baidu.platform.a.i;

import com.baidu.mapapi.search.share.LocationShareURLOption;
import com.baidu.mapapi.search.share.OnGetShareUrlResultListener;
import com.baidu.mapapi.search.share.PoiDetailShareURLOption;
import com.baidu.mapapi.search.share.RouteShareURLOption;
import com.baidu.platform.base.SearchType;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class g extends com.baidu.platform.base.a implements a {
    OnGetShareUrlResultListener g = null;

    @Override // com.baidu.platform.a.i.a
    public boolean a(PoiDetailShareURLOption poiDetailShareURLOption) {
        f fVar = new f();
        fVar.a(SearchType.POI_DETAIL_SHARE);
        return a(new c(poiDetailShareURLOption), this.g, fVar);
    }

    @Override // com.baidu.platform.a.i.a
    public boolean a(LocationShareURLOption locationShareURLOption) {
        f fVar = new f();
        fVar.a(SearchType.LOCATION_SEARCH_SHARE);
        return a(new b(locationShareURLOption), this.g, fVar);
    }

    @Override // com.baidu.platform.a.i.a
    public boolean a(RouteShareURLOption routeShareURLOption) {
        d dVar = new d();
        dVar.a(SearchType.ROUTE_PLAN_SHARE);
        return a(new e(routeShareURLOption), this.g, dVar);
    }

    @Override // com.baidu.platform.a.i.a
    public void a(OnGetShareUrlResultListener onGetShareUrlResultListener) {
        this.c.lock();
        this.g = onGetShareUrlResultListener;
        this.c.unlock();
    }

    @Override // com.baidu.platform.a.i.a
    public void a() {
        this.c.lock();
        this.g = null;
        this.c.unlock();
    }
}
