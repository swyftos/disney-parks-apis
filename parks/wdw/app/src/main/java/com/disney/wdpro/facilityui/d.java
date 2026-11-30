package com.disney.wdpro.facilityui;

import android.content.Context;
import android.net.Uri;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facilityui.activities.EarlyAdmissionsOptionsActivity;
import com.disney.wdpro.facilityui.activities.ParkHoursActivity;
import com.disney.wdpro.facilityui.activities.ParkHoursScheduleActivity;
import com.disney.wdpro.facilityui.viewmodels.s2;
import com.disney.wdpro.midichlorian.ProxyFactory;
import java.util.List;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public class d {
    public static final String DEFAULT_FACILITY_DETAILS_NAVIGATION_PROVIDER = "defaultFacilityDetailsNavigationProvider";
    public static final String GENERIC_BAIDU_MAP_PROVIDER = "genericBaiduMapProvider";
    public static final String GENERIC_DISNEY_MAP_PROVIDER_DELEGATE = "genericDisneyMapProviderDelegate";
    public static final String LEGACY_BAIDU_MAP_PROVIDER = "legacyBaiduMapProvider";
    public static final String LEGACY_DISNEY_MAP_PROVIDER_DELEGATE = "legacyDisneyMapProviderDelegate";
    public static final String PARK_HOURS_ADAPTER = "parkHoursAdapter";
    public static final String TODAY_PARK_HOURS_ADAPTER = "todayParkHoursAdapter";

    @Named("view_models")
    public androidx.lifecycle.r1 A(com.disney.wdpro.facilityui.viewmodels.p2 p2Var) {
        return p2Var;
    }

    @Named("view_models")
    public androidx.lifecycle.r1 B(com.disney.wdpro.facilityui.search.l0 l0Var) {
        return l0Var;
    }

    @Named("view_models")
    androidx.lifecycle.r1 C(com.disney.wdpro.facilityui.manager.i iVar) {
        return new s2(iVar);
    }

    @Singleton
    protected hn.a D(Context context, com.disney.wdpro.commons.i18n.a aVar) {
        return hn.a.b(context, aVar);
    }

    @Singleton
    protected List<com.disney.wdpro.facilityui.business.x> E(com.disney.wdpro.facilityui.business.d dVar, com.disney.wdpro.facilityui.business.a0 a0Var, com.disney.wdpro.facilityui.business.i0 i0Var, com.disney.wdpro.facilityui.business.y yVar, com.disney.wdpro.facilityui.business.d0 d0Var, com.disney.wdpro.facilityui.business.g gVar, com.disney.wdpro.facilityui.business.r rVar, com.disney.wdpro.facilityui.business.i iVar, com.disney.wdpro.facilityui.business.g0 g0Var, com.disney.wdpro.facilityui.business.k0 k0Var, com.disney.wdpro.facilityui.business.k kVar, com.disney.wdpro.facilityui.business.m0 m0Var, com.disney.wdpro.facilityui.business.m mVar) {
        return com.google.common.collect.q1.l(new com.disney.wdpro.facilityui.business.x[]{dVar, a0Var, i0Var, d0Var, kVar, gVar, rVar, iVar, yVar, g0Var, k0Var, m0Var, mVar});
    }

    @Named(TODAY_PARK_HOURS_ADAPTER)
    public com.disney.wdpro.commons.adapter.c F(com.disney.wdpro.facilityui.adapters.parkhours.b bVar) {
        return bVar;
    }

    @Named(TODAY_PARK_HOURS_ADAPTER)
    public com.disney.wdpro.commons.adapter.c G(com.disney.wdpro.facilityui.adapters.parkhours.p pVar) {
        return pVar;
    }

    @Named(TODAY_PARK_HOURS_ADAPTER)
    public com.disney.wdpro.commons.adapter.c H(com.disney.wdpro.facilityui.adapters.parkhours.q qVar) {
        return qVar;
    }

    @Named(TODAY_PARK_HOURS_ADAPTER)
    public com.disney.wdpro.commons.adapter.c I(com.disney.wdpro.facilityui.adapters.parkhours.r rVar) {
        return rVar;
    }

    @Named(TODAY_PARK_HOURS_ADAPTER)
    public com.disney.wdpro.commons.adapter.c J(com.disney.wdpro.facilityui.adapters.parkhours.c cVar) {
        return cVar;
    }

    @Named(TODAY_PARK_HOURS_ADAPTER)
    public com.disney.wdpro.commons.adapter.c K(com.disney.wdpro.facilityui.adapters.parkhours.p pVar) {
        return pVar;
    }

    @Named("WaitTimesSortingRegex")
    public String L(Context context) {
        return context.getString(o2.finder_list_sorter_english_regex);
    }

    @Singleton
    public com.disney.wdpro.facilityui.adapters.a M(Context context, com.disney.wdpro.facilityui.business.u uVar, com.disney.wdpro.facilityui.business.v vVar, com.disney.wdpro.facilityui.fragments.y0 y0Var, LiveConfigurations liveConfigurations, com.disney.wdpro.commons.utils.l lVar) {
        return new com.disney.wdpro.facilityui.adapters.a(context, uVar, vVar, y0Var, liveConfigurations, lVar);
    }

    @Singleton
    protected com.disney.wdpro.facilityui.fragments.detail.config.x1 N(com.disney.wdpro.facilityui.fragments.detail.config.e eVar) {
        return eVar;
    }

    @Singleton
    public com.disney.wdpro.facilityui.manager.j0 O(ProxyFactory proxyFactory, com.disney.wdpro.facilityui.manager.l0 l0Var) {
        return (com.disney.wdpro.facilityui.manager.j0) proxyFactory.createProxy(l0Var);
    }

    @Singleton
    protected com.disney.wdpro.analytics.a b() {
        return new com.disney.wdpro.analytics.d();
    }

    @Singleton
    protected com.disney.wdpro.facilityui.manager.a c(ProxyFactory proxyFactory, com.disney.wdpro.facilityui.manager.e eVar) {
        return (com.disney.wdpro.facilityui.manager.a) proxyFactory.createProxy(eVar);
    }

    @Singleton
    public com.disney.wdpro.facilityui.manager.i d(oo.e0 e0Var, @Named("ioDispatcher") kotlinx.coroutines.l0 l0Var) {
        return new com.disney.wdpro.facilityui.manager.i(e0Var, l0Var);
    }

    @Named("view_models")
    public androidx.lifecycle.r1 e(com.disney.wdpro.facilityui.viewmodels.i iVar) {
        return iVar;
    }

    @Singleton
    public com.disney.wdpro.commons.deeplink.c0 f(final Context context, im0.a<oo.m> aVar) {
        com.disney.wdpro.commons.deeplink.b bVar = new com.disney.wdpro.commons.deeplink.b();
        bVar.register(com.disney.wdpro.commons.deeplink.g0.PARKHOURS.getLink(), new IntentNavigationEntry.b(ParkHoursActivity.q1(context, com.disney.wdpro.facilityui.manager.n0.b.PARK_HOURS_TAB)).m());
        bVar.register(com.disney.wdpro.commons.deeplink.g0.SHOWTIMES.getLink(), new IntentNavigationEntry.b(ParkHoursActivity.q1(context, com.disney.wdpro.facilityui.manager.n0.b.TODAY_TAB)).m());
        String link = com.disney.wdpro.commons.deeplink.g0.ANNUAL_PASSHOLDERS.getLink();
        com.disney.wdpro.facilityui.manager.n0.b bVar2 = com.disney.wdpro.facilityui.manager.n0.b.BLOCKOUT_TAB;
        bVar.register(link, new IntentNavigationEntry.b(ParkHoursActivity.q1(context, bVar2)).m());
        bVar.register(com.disney.wdpro.commons.deeplink.g0.PASSES_BLOCKOUT.getLink(), new IntentNavigationEntry.b(ParkHoursActivity.q1(context, bVar2)).m());
        bVar.register(com.disney.wdpro.commons.deeplink.g0.MAGIC_HOURS.getLink(), new IntentNavigationEntry.b(EarlyAdmissionsOptionsActivity.k1(context)).m());
        bVar.register(com.disney.wdpro.commons.deeplink.g0.SCHEDULE.getLink(), new Function1() { // from class: com.disney.wdpro.facilityui.c
            public final Object invoke(Object obj) {
                return new IntentNavigationEntry.b(ParkHoursScheduleActivity.f1(context, Uri.decode(((Uri) obj).getQueryParameter("schedule")))).m();
            }
        });
        bVar.register(com.disney.wdpro.commons.deeplink.q.AVAILABILITY_LIST.getLink(), new IntentNavigationEntry.b(com.disney.wdpro.facilityui.activities.c.INSTANCE.a(context)).withAnimations(new NavigationEntry.b(f2.slide_in_from_right, f2.slide_out_to_left)).m());
        return bVar;
    }

    @Singleton
    protected com.disney.wdpro.facilityui.fragments.finder.c g() {
        return new com.disney.wdpro.facilityui.fragments.finder.a();
    }

    @Singleton
    @Named(DEFAULT_FACILITY_DETAILS_NAVIGATION_PROVIDER)
    protected com.disney.wdpro.facilityui.fragments.finder.d h() {
        return new com.disney.wdpro.facilityui.fragments.finder.b();
    }

    @Singleton
    protected vo.a<?> i(vo.a.C0205a c0205a) {
        return c0205a;
    }

    @Named("view_models")
    public androidx.lifecycle.r1 j(com.disney.wdpro.facilityui.viewmodels.n nVar) {
        return nVar;
    }

    @Named("view_models")
    public androidx.lifecycle.r1 k(com.disney.wdpro.facilityui.viewmodels.d0 d0Var) {
        return d0Var;
    }

    @Named("view_models")
    public androidx.lifecycle.r1 l(com.disney.wdpro.facilityui.manager.p pVar, com.disney.wdpro.facilityui.util.p pVar2) {
        return new com.disney.wdpro.facilityui.viewmodels.k0(pVar, pVar2);
    }

    @Singleton
    public gp.y m(gp.f fVar) {
        return fVar;
    }

    @Named("view_models")
    public androidx.lifecycle.r1 n(com.disney.wdpro.facilityui.viewmodels.g1 g1Var) {
        return g1Var;
    }

    @Singleton
    com.disney.wdpro.facilityui.fragments.detail.n.e o(oo.r rVar, com.disney.wdpro.commons.utils.a aVar) {
        return new x1(rVar, aVar);
    }

    @Named("view_models")
    public androidx.lifecycle.r1 p(com.disney.wdpro.facilityui.viewmodels.c2 c2Var) {
        return c2Var;
    }

    @Named("view_models")
    public androidx.lifecycle.r1 q(com.disney.wdpro.facilityui.viewmodels.f2 f2Var) {
        return f2Var;
    }

    @Named(PARK_HOURS_ADAPTER)
    public com.disney.wdpro.commons.adapter.c r(com.disney.wdpro.facilityui.adapters.parkhours.c cVar) {
        return cVar;
    }

    @Named(PARK_HOURS_ADAPTER)
    public com.disney.wdpro.commons.adapter.c s(com.disney.wdpro.facilityui.adapters.parkhours.i iVar) {
        return iVar;
    }

    @Named(PARK_HOURS_ADAPTER)
    public com.disney.wdpro.commons.adapter.c t(com.disney.wdpro.facilityui.adapters.parkhours.i iVar) {
        return iVar;
    }

    @Named(PARK_HOURS_ADAPTER)
    public com.disney.wdpro.commons.adapter.c u(com.disney.wdpro.facilityui.adapters.parkhours.e eVar) {
        return eVar;
    }

    @Named(PARK_HOURS_ADAPTER)
    public com.disney.wdpro.commons.adapter.c v(com.disney.wdpro.facilityui.adapters.parkhours.b bVar) {
        return bVar;
    }

    @Named(PARK_HOURS_ADAPTER)
    public com.disney.wdpro.commons.adapter.c w(com.disney.wdpro.facilityui.adapters.parkhours.l lVar) {
        return lVar;
    }

    @Singleton
    protected com.disney.wdpro.facilityui.manager.p0 x(ProxyFactory proxyFactory, com.disney.wdpro.facilityui.manager.a1 a1Var) {
        return (com.disney.wdpro.facilityui.manager.p0) proxyFactory.createProxy(a1Var);
    }

    @Named(PARK_HOURS_ADAPTER)
    public com.disney.wdpro.commons.adapter.c y(com.disney.wdpro.facilityui.adapters.parkhours.o oVar) {
        return oVar;
    }

    @Named("view_models")
    androidx.lifecycle.r1 z(@Named("finderDB") com.disney.wdpro.dash.couchbase.w wVar) {
        return new com.disney.wdpro.facilityui.viewmodels.i2(wVar, wVar.F(com.disney.wdpro.dash.couchbase.i.a.EXPERIENCE));
    }
}
