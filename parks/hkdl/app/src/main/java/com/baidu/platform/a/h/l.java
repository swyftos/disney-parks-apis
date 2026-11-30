package com.baidu.platform.a.h;

import com.baidu.mapapi.search.route.BikingRoutePlanOption;
import com.baidu.mapapi.search.route.DrivingRoutePlanOption;
import com.baidu.mapapi.search.route.IndoorRoutePlanOption;
import com.baidu.mapapi.search.route.MassTransitRoutePlanOption;
import com.baidu.mapapi.search.route.OnGetRoutePlanResultListener;
import com.baidu.mapapi.search.route.TransitRoutePlanOption;
import com.baidu.mapapi.search.route.WalkingRoutePlanOption;
import com.baidu.platform.base.SearchType;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class l extends com.baidu.platform.base.a implements e {
    private OnGetRoutePlanResultListener g = null;

    @Override // com.baidu.platform.a.h.e
    public void a(OnGetRoutePlanResultListener onGetRoutePlanResultListener) {
        this.c.lock();
        this.g = onGetRoutePlanResultListener;
        this.c.unlock();
    }

    @Override // com.baidu.platform.a.h.e
    public boolean b(WalkingRoutePlanOption walkingRoutePlanOption) {
        h hVar = new h();
        hVar.a(SearchType.INTEGRAL_ROUTE);
        return a(new i(walkingRoutePlanOption), this.g, hVar);
    }

    @Override // com.baidu.platform.a.h.e
    public boolean a(TransitRoutePlanOption transitRoutePlanOption) {
        n nVar = new n();
        nVar.a(SearchType.TRANSIT_ROUTE);
        return a(new o(transitRoutePlanOption), this.g, nVar);
    }

    @Override // com.baidu.platform.a.h.e
    public boolean a(MassTransitRoutePlanOption massTransitRoutePlanOption) {
        j jVar = new j();
        jVar.a(SearchType.MASS_TRANSIT_ROUTE);
        return a(new k(massTransitRoutePlanOption), this.g, jVar);
    }

    @Override // com.baidu.platform.a.h.e
    public boolean a(WalkingRoutePlanOption walkingRoutePlanOption) {
        p pVar = new p();
        pVar.a(SearchType.WALK_ROUTE);
        return a(new q(walkingRoutePlanOption), this.g, pVar);
    }

    @Override // com.baidu.platform.a.h.e
    public boolean a(IndoorRoutePlanOption indoorRoutePlanOption) {
        f fVar = new f();
        fVar.a(SearchType.INDOOR_ROUTE);
        return a(new g(indoorRoutePlanOption), this.g, fVar);
    }

    @Override // com.baidu.platform.a.h.e
    public boolean a(DrivingRoutePlanOption drivingRoutePlanOption) {
        c cVar = new c();
        cVar.a(SearchType.DRIVE_ROUTE);
        return a(new d(drivingRoutePlanOption), this.g, cVar);
    }

    @Override // com.baidu.platform.a.h.e
    public boolean a(BikingRoutePlanOption bikingRoutePlanOption) {
        a aVar = new a();
        aVar.a(SearchType.BIKE_ROUTE);
        return a(new b(bikingRoutePlanOption), this.g, aVar);
    }

    @Override // com.baidu.platform.a.h.e
    public void a() {
        this.c.lock();
        this.g = null;
        this.c.unlock();
    }
}
