package com.disney.wdpro.park.activities;

import androidx.lifecycle.u1;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.config.Vendomatic;
import javax.inject.Named;
import m10.z0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class x implements bl0.b<FinderActivity> {
    public static void A(FinderActivity finderActivity, qm.r rVar) {
        finderActivity.timeTracker = rVar;
    }

    public static void B(FinderActivity finderActivity, a30.o oVar) {
        finderActivity.tutorialUtils = oVar;
    }

    public static void C(FinderActivity finderActivity, Vendomatic vendomatic) {
        finderActivity.vendomatic = vendomatic;
    }

    public static void D(FinderActivity finderActivity, u1.c cVar) {
        finderActivity.viewModelProviderFactory = cVar;
    }

    public static void a(FinderActivity finderActivity, com.disney.wdpro.commons.monitor.d dVar) {
        finderActivity.analyticsTimeTracker = dVar;
    }

    public static void b(FinderActivity finderActivity, com.google.common.base.m<w00.b> mVar) {
        finderActivity.autoLoginHandlerOptional = mVar;
    }

    public static void c(FinderActivity finderActivity, c10.c cVar) {
        finderActivity.brazeHelper = cVar;
    }

    public static void d(FinderActivity finderActivity, bl0.a<ep.m> aVar) {
        finderActivity.dbManager = aVar;
    }

    public static void e(FinderActivity finderActivity, ep.h hVar) {
        finderActivity.ddAnimationUtils = hVar;
    }

    public static void f(FinderActivity finderActivity, v10.s sVar) {
        finderActivity.deepLinkDispatcher = sVar;
    }

    @Named("locationSettingsDefault")
    public static void g(FinderActivity finderActivity, q80.m mVar) {
        finderActivity.defaultLocationSettings = mVar;
    }

    public static void h(FinderActivity finderActivity, so.a aVar) {
        finderActivity.disneyLocale = aVar;
    }

    public static void i(FinderActivity finderActivity, js.j jVar) {
        finderActivity.experienceRepository = jVar;
    }

    public static void j(FinderActivity finderActivity, b20.b bVar) {
        finderActivity.finderConfiguration = bVar;
    }

    public static void k(FinderActivity finderActivity, bl0.a<v10.y> aVar) {
        finderActivity.finderDeepLinkHandler = aVar;
    }

    public static void l(FinderActivity finderActivity, ep.m mVar) {
        finderActivity.googlePlayServicesChecker = mVar;
    }

    public static void m(FinderActivity finderActivity, x80.b bVar) {
        finderActivity.gradientVisibilityState = bVar;
    }

    @Named("launcherRegistration")
    public static void n(FinderActivity finderActivity, n70.g gVar) {
        finderActivity.launcherRegistration = gVar;
    }

    public static void o(FinderActivity finderActivity, LiveConfigurations liveConfigurations) {
        finderActivity.liveConfigurations = liveConfigurations;
    }

    public static void p(FinderActivity finderActivity, com.google.common.base.m<ep.o> mVar) {
        finderActivity.locationEventListener = mVar;
    }

    public static void q(FinderActivity finderActivity, com.disney.wdpro.commons.monitor.l lVar) {
        finderActivity.locationMonitor = lVar;
    }

    @Named("locationSettingsOnboarding")
    public static void r(FinderActivity finderActivity, q80.m mVar) {
        finderActivity.onboardingLocationSettings = mVar;
    }

    public static void s(FinderActivity finderActivity, com.disney.wdpro.commons.n nVar) {
        finderActivity.parkAppConfiguration = nVar;
    }

    public static void t(FinderActivity finderActivity, ep.q qVar) {
        finderActivity.parkLibLocalizationUtils = qVar;
    }

    public static void u(FinderActivity finderActivity, e30.a aVar) {
        finderActivity.parkWorkManagerUtils = aVar;
    }

    public static void v(FinderActivity finderActivity, ep.v vVar) {
        finderActivity.performanceTrackingUtil = vVar;
    }

    public static void w(FinderActivity finderActivity, q80.a0 a0Var) {
        finderActivity.permissionsUtil = a0Var;
    }

    public static void x(FinderActivity finderActivity, wm.a aVar) {
        finderActivity.pushNav = aVar;
    }

    public static void y(FinderActivity finderActivity, z20.f fVar) {
        finderActivity.splashAnimationHelper = fVar;
    }

    public static void z(FinderActivity finderActivity, z0 z0Var) {
        finderActivity.startupMessages = z0Var;
    }
}
