package xv;

import android.content.Context;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.park.model.PersonalizationsRequest;
import com.disney.wdpro.support.dashboard.CardItem;
import com.disney.wdpro.support.dashboard.CardSource;
import java.util.List;
import javax.inject.Named;
import javax.inject.Singleton;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class c {

    class a implements n10.d {
        a() {
        }

        public List<PersonalizationsRequest.MobileOrderStatus> a() {
            return null;
        }
    }

    @Singleton
    js.c a(ln0.m mVar) {
        return new hp.l(mVar.d("finder.82603"), jw.e.DASHBOARD);
    }

    @Named("DashboardSources")
    CardSource b(com.disney.wdpro.park.dashboard.sources.a aVar) {
        return aVar;
    }

    @Named("DashboardSources")
    CardSource c(com.disney.wdpro.park.dashboard.sources.c cVar) {
        return cVar;
    }

    @Named("DashboardSources")
    CardSource d(com.disney.wdpro.park.dashboard.sources.e eVar) {
        return eVar;
    }

    @Singleton
    @Named("DashboardCache")
    public m10.h e(ln0.m mVar, qm.n nVar) {
        return new m10.b(mVar.d("dashboard.82603").H(), CardItem.Feature.DASHBOARD, nVar);
    }

    @Singleton
    js.f f(ln0.m mVar, bp.a aVar) {
        return new hp.p(mVar.d("finder.82603"), jw.e.DASHBOARD, aVar);
    }

    @Named("DashboardSources")
    CardSource g(com.disney.wdpro.park.dashboard.sources.p pVar) {
        return pVar;
    }

    @Singleton
    js.h h(ln0.m mVar) {
        return new hp.q(mVar.d("finder.82603"), jw.e.DASHBOARD);
    }

    @Named("DashboardSources")
    CardSource i(ProxyFactory proxyFactory, com.disney.wdpro.park.dashboard.sources.s sVar) {
        return (CardSource) proxyFactory.createProxy(sVar);
    }

    @Singleton
    o10.h j() {
        return new uv.a();
    }

    @Named("DashboardSources")
    CardSource k(com.disney.wdpro.park.dashboard.sources.v vVar) {
        return vVar;
    }

    @Named("DashboardSources")
    CardSource l(com.disney.wdpro.park.dashboard.sources.x xVar) {
        return xVar;
    }

    @Singleton
    js.b0 m(ln0.m mVar) {
        return new hp.j0(mVar.d("finder.82603"), jw.e.MOBILE_NETWORK);
    }

    @Singleton
    n10.d n() {
        return new a();
    }

    @Named("DashboardSources")
    CardSource o(gw.a aVar) {
        return aVar;
    }

    @Named("DashboardSources")
    CardSource p(com.disney.wdpro.park.dashboard.sources.a0 a0Var) {
        return a0Var;
    }

    @Named("DashboardSources")
    CardSource q(com.disney.wdpro.park.dashboard.sources.n nVar) {
        return nVar;
    }

    @Named("DashboardSources")
    CardSource r(qt.i0 i0Var, Context context, com.disney.wdpro.commons.x xVar, js.m mVar, com.disney.wdpro.commons.monitor.l lVar, com.disney.wdpro.facilityui.fragments.y0 y0Var, b30.q qVar, com.disney.wdpro.park.analytics.f fVar) {
        return new com.disney.wdpro.park.dashboard.sources.f0(i0Var, context, xVar, com.disney.wdpro.commons.deeplink.a0.SHOWTIMES.getLink(), com.disney.wdpro.commons.deeplink.a0.PARKHOURS.getLink(), mVar, lVar, y0Var, qVar, fVar);
    }

    @Named("DashboardSources")
    CardSource s(com.disney.wdpro.park.dashboard.sources.g0 g0Var) {
        return g0Var;
    }
}
