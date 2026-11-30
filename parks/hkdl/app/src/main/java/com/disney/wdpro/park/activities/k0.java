package com.disney.wdpro.park.activities;

import javax.inject.Named;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class k0 implements bl0.b<SplashActivity> {
    public static void a(SplashActivity splashActivity, xo.a aVar) {
        splashActivity.ageBandPolicy = aVar;
    }

    public static void b(SplashActivity splashActivity, w20.a aVar) {
        splashActivity.ageBlockingNavigator = aVar;
    }

    public static void c(SplashActivity splashActivity, com.disney.wdpro.park.analytics.f fVar) {
        splashActivity.analyticsUtil = fVar;
    }

    public static void d(SplashActivity splashActivity, bl0.a<w00.r> aVar) {
        splashActivity.finderNavigationEntriesProvider = aVar;
    }

    @Named("ioDispatcher")
    public static void e(SplashActivity splashActivity, l0 l0Var) {
        splashActivity.ioDispatcher = l0Var;
    }

    public static void f(SplashActivity splashActivity, v10.b0 b0Var) {
        splashActivity.mainDeepLinkHandler = b0Var;
    }

    public static void g(SplashActivity splashActivity, com.disney.wdpro.commons.n nVar) {
        splashActivity.parkAppConfig = nVar;
    }

    public static void h(SplashActivity splashActivity, ep.v vVar) {
        splashActivity.performanceTrackingUtil = vVar;
    }

    public static void i(SplashActivity splashActivity, wm.a aVar) {
        splashActivity.pushNav = aVar;
    }

    public static void j(SplashActivity splashActivity, z20.f fVar) {
        splashActivity.splashAnimationHelper = fVar;
    }

    public static void k(SplashActivity splashActivity, bl0.a<com.disney.wdpro.commons.monitor.d> aVar) {
        splashActivity.timeTracker = aVar;
    }

    public static void l(SplashActivity splashActivity, a30.o oVar) {
        splashActivity.tutorialUtils = oVar;
    }
}
