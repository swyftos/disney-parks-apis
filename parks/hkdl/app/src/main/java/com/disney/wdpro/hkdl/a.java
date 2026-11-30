package com.disney.wdpro.hkdl;

import bl0.b;
import com.disney.wdpro.flutter.commons.FlutterParkEngineManager;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.park.analytics.i;
import com.disney.wdpro.service.model.ProfileEnvironment;
import com.squareup.otto.StickyEventBus;
import javax.inject.Provider;
import js.d0;
import js.m;
import js.n;
import jw.j;
import lm.c;
import y20.z;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class a implements b<HKDLApplication> {
    public static void a(HKDLApplication hKDLApplication, i iVar) {
        hKDLApplication.appInstanceIdProvider = iVar;
    }

    public static void b(HKDLApplication hKDLApplication, AuthenticationManager authenticationManager) {
        hKDLApplication.authenticationManager = authenticationManager;
    }

    public static void c(HKDLApplication hKDLApplication, Provider<wt.a> provider) {
        hKDLApplication.baseMapProviderProvider = provider;
    }

    public static void d(HKDLApplication hKDLApplication, m mVar) {
        hKDLApplication.facilityRepository = mVar;
    }

    public static void e(HKDLApplication hKDLApplication, n nVar) {
        hKDLApplication.facilityStatusRepository = nVar;
    }

    public static void f(HKDLApplication hKDLApplication, FlutterParkEngineManager flutterParkEngineManager) {
        hKDLApplication.flutterEngineManager = flutterParkEngineManager;
    }

    public static void g(HKDLApplication hKDLApplication, j jVar) {
        hKDLApplication.hkdlSecretConfig = jVar;
    }

    public static void h(HKDLApplication hKDLApplication, ProfileEnvironment profileEnvironment) {
        hKDLApplication.profileEnvironment = profileEnvironment;
    }

    public static void i(HKDLApplication hKDLApplication, d0 d0Var) {
        hKDLApplication.schedulesRepository = d0Var;
    }

    public static void j(HKDLApplication hKDLApplication, StickyEventBus stickyEventBus) {
        hKDLApplication.stickyEventBus = stickyEventBus;
    }

    public static void k(HKDLApplication hKDLApplication, c cVar) {
        hKDLApplication.themeBridge = cVar;
    }

    public static void l(HKDLApplication hKDLApplication, z zVar) {
        hKDLApplication.tripExploreNavBarOmnibusConfig = zVar;
    }
}
