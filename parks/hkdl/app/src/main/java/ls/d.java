package ls;

import android.content.Context;
import android.net.Uri;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facilityui.activities.EarlyAdmissionsOptionsActivity;
import com.disney.wdpro.facilityui.activities.ParkHoursActivity;
import com.disney.wdpro.facilityui.activities.ParkHoursScheduleActivity;
import com.disney.wdpro.midichlorian.ProxyFactory;
import iu.s2;
import java.util.List;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class d {
    @Named("view_models")
    public androidx.lifecycle.r1 A(iu.p2 p2Var) {
        return p2Var;
    }

    @Named("view_models")
    public androidx.lifecycle.r1 B(eu.l0 l0Var) {
        return l0Var;
    }

    @Named("view_models")
    androidx.lifecycle.r1 C(qt.g gVar) {
        return new s2(gVar);
    }

    @Singleton
    protected lp.a D(Context context, so.a aVar) {
        return lp.a.b(context, aVar);
    }

    @Singleton
    protected List<qs.x> E(qs.d dVar, qs.a0 a0Var, qs.i0 i0Var, qs.y yVar, qs.d0 d0Var, qs.g gVar, qs.r rVar, qs.i iVar, qs.g0 g0Var, qs.k0 k0Var, qs.k kVar, qs.m0 m0Var, qs.m mVar) {
        return com.google.common.collect.u0.k(new qs.x[]{dVar, a0Var, i0Var, d0Var, kVar, gVar, rVar, iVar, yVar, g0Var, k0Var, m0Var, mVar});
    }

    @Named("todayParkHoursAdapter")
    public com.disney.wdpro.commons.adapter.c F(os.b bVar) {
        return bVar;
    }

    @Named("todayParkHoursAdapter")
    public com.disney.wdpro.commons.adapter.c G(os.p pVar) {
        return pVar;
    }

    @Named("todayParkHoursAdapter")
    public com.disney.wdpro.commons.adapter.c H(os.q qVar) {
        return qVar;
    }

    @Named("todayParkHoursAdapter")
    public com.disney.wdpro.commons.adapter.c I(os.r rVar) {
        return rVar;
    }

    @Named("todayParkHoursAdapter")
    public com.disney.wdpro.commons.adapter.c J(os.c cVar) {
        return cVar;
    }

    @Named("todayParkHoursAdapter")
    public com.disney.wdpro.commons.adapter.c K(os.p pVar) {
        return pVar;
    }

    @Named("WaitTimesSortingRegex")
    public String L(Context context) {
        return context.getString(n2.finder_list_sorter_english_regex);
    }

    @Singleton
    public ns.a M(Context context, qs.u uVar, qs.v vVar, com.disney.wdpro.facilityui.fragments.y0 y0Var, LiveConfigurations liveConfigurations, bp.l lVar) {
        return new ns.a(context, uVar, vVar, y0Var, liveConfigurations, lVar);
    }

    @Singleton
    protected bt.x1 N(bt.e eVar) {
        return eVar;
    }

    @Singleton
    protected qm.a b() {
        return new qm.c();
    }

    @Singleton
    protected qt.a c(ProxyFactory proxyFactory, qt.e eVar) {
        return (qt.a) proxyFactory.createProxy(eVar);
    }

    @Singleton
    public qt.g d(js.d0 d0Var, @Named("ioDispatcher") kotlinx.coroutines.l0 l0Var) {
        return new qt.g(d0Var, l0Var);
    }

    @Named("view_models")
    public androidx.lifecycle.r1 e(iu.i iVar) {
        return iVar;
    }

    @Singleton
    public com.disney.wdpro.commons.deeplink.x f(final Context context, bl0.a<js.m> aVar) {
        com.disney.wdpro.commons.deeplink.b bVar = new com.disney.wdpro.commons.deeplink.b();
        bVar.register(com.disney.wdpro.commons.deeplink.a0.PARKHOURS.getLink(), new IntentNavigationEntry.b(ParkHoursActivity.j2(context, qt.g0.b.PARK_HOURS_TAB)).build());
        bVar.register(com.disney.wdpro.commons.deeplink.a0.SHOWTIMES.getLink(), new IntentNavigationEntry.b(ParkHoursActivity.j2(context, qt.g0.b.TODAY_TAB)).build());
        String link = com.disney.wdpro.commons.deeplink.a0.ANNUAL_PASSHOLDERS.getLink();
        qt.g0.b bVar2 = qt.g0.b.BLOCKOUT_TAB;
        bVar.register(link, new IntentNavigationEntry.b(ParkHoursActivity.j2(context, bVar2)).build());
        bVar.register(com.disney.wdpro.commons.deeplink.a0.PASSES_BLOCKOUT.getLink(), new IntentNavigationEntry.b(ParkHoursActivity.j2(context, bVar2)).build());
        bVar.register(com.disney.wdpro.commons.deeplink.a0.MAGIC_HOURS.getLink(), new IntentNavigationEntry.b(EarlyAdmissionsOptionsActivity.Y1(context)).build());
        bVar.register(com.disney.wdpro.commons.deeplink.a0.SCHEDULE.getLink(), new Function1() { // from class: ls.c
            public final Object invoke(Object obj) {
                return new IntentNavigationEntry.b(ParkHoursScheduleActivity.P1(context, Uri.decode(((Uri) obj).getQueryParameter("schedule")))).build();
            }
        });
        bVar.register(com.disney.wdpro.commons.deeplink.n.AVAILABILITY_LIST.getLink(), new IntentNavigationEntry.b(ms.c.INSTANCE.a(context)).withAnimations(new NavigationEntry.b(e2.slide_in_from_right, e2.slide_out_to_left)).build());
        return bVar;
    }

    @Singleton
    protected jt.c g() {
        return new jt.a();
    }

    @Singleton
    @Named("defaultFacilityDetailsNavigationProvider")
    protected jt.d h() {
        return new jt.b();
    }

    @Singleton
    protected ct.a<?> i(ct.a.C0057a c0057a) {
        return c0057a;
    }

    @Named("view_models")
    public androidx.lifecycle.r1 j(iu.n nVar) {
        return nVar;
    }

    @Named("view_models")
    public androidx.lifecycle.r1 k(iu.d0 d0Var) {
        return d0Var;
    }

    @Named("view_models")
    public androidx.lifecycle.r1 l(qt.m mVar, gu.p pVar) {
        return new iu.k0(mVar, pVar);
    }

    @Singleton
    public au.y m(au.f fVar) {
        return fVar;
    }

    @Named("view_models")
    public androidx.lifecycle.r1 n(iu.g1 g1Var) {
        return g1Var;
    }

    @Singleton
    zs.k.e o(js.r rVar, bp.a aVar) {
        return new w1(rVar, aVar);
    }

    @Named("view_models")
    public androidx.lifecycle.r1 p(iu.c2 c2Var) {
        return c2Var;
    }

    @Named("view_models")
    public androidx.lifecycle.r1 q(iu.f2 f2Var) {
        return f2Var;
    }

    @Named("parkHoursAdapter")
    public com.disney.wdpro.commons.adapter.c r(os.c cVar) {
        return cVar;
    }

    @Named("parkHoursAdapter")
    public com.disney.wdpro.commons.adapter.c s(os.i iVar) {
        return iVar;
    }

    @Named("parkHoursAdapter")
    public com.disney.wdpro.commons.adapter.c t(os.i iVar) {
        return iVar;
    }

    @Named("parkHoursAdapter")
    public com.disney.wdpro.commons.adapter.c u(os.e eVar) {
        return eVar;
    }

    @Named("parkHoursAdapter")
    public com.disney.wdpro.commons.adapter.c v(os.b bVar) {
        return bVar;
    }

    @Named("parkHoursAdapter")
    public com.disney.wdpro.commons.adapter.c w(os.l lVar) {
        return lVar;
    }

    @Singleton
    protected qt.i0 x(ProxyFactory proxyFactory, qt.t0 t0Var) {
        return (qt.i0) proxyFactory.createProxy(t0Var);
    }

    @Named("parkHoursAdapter")
    public com.disney.wdpro.commons.adapter.c y(os.o oVar) {
        return oVar;
    }

    @Named("view_models")
    androidx.lifecycle.r1 z(@Named("finderDB") ln0.w wVar) {
        return new iu.i2(wVar, wVar.F(ep.i.a.EXPERIENCE));
    }
}
