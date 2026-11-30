package com.disney.wdpro.park;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import java.util.Optional;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes22.dex */
public final class g2 implements jm0.e<androidx.lifecycle.r1> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<com.disney.wdpro.park.analytics.f> analyticsUtilProvider;
    private final jm0.j<com.disney.wdpro.dash.couchbase.d> appLifecycleStateProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<com.disney.wdpro.park.braze.c> brazeHelperProvider;
    private final jm0.j<com.disney.wdpro.park.dashboard.i> cardsProvider;
    private final jm0.j<kotlinx.coroutines.l0> coroutineDispatcherProvider;
    private final jm0.j<Optional<com.disney.wdpro.dash.dash_secure.k>> dashSecureManagerProvider;
    private final jm0.j<com.disney.wdpro.park.dashboard.sources.g> dashboardHeaderDelegateProvider;
    private final jm0.j<com.disney.wdpro.park.dashboard.k> dashboardSourcesProvider;
    private final n1 module;
    private final jm0.j<com.disney.wdpro.dash.couchbase.t> performanceTrackingUtilProvider;
    private final jm0.j<com.disney.wdpro.park.tutorial.p> tutorialUtilsProvider;
    private final jm0.j<com.disney.wdpro.dash.userEvent.h> userEventManagerProvider;
    private final jm0.j<com.disney.wdpro.support.video.a0> videoPlayerDelegateProvider;

    private g2(n1 n1Var, jm0.j<com.disney.wdpro.park.dashboard.i> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.dash.couchbase.t> jVar4, jm0.j<com.disney.wdpro.park.tutorial.p> jVar5, jm0.j<com.disney.wdpro.dash.couchbase.d> jVar6, jm0.j<com.disney.wdpro.park.braze.c> jVar7, jm0.j<com.disney.wdpro.park.analytics.f> jVar8, jm0.j<com.disney.wdpro.park.dashboard.sources.g> jVar9, jm0.j<kotlinx.coroutines.l0> jVar10, jm0.j<com.disney.wdpro.dash.userEvent.h> jVar11, jm0.j<com.disney.wdpro.support.video.a0> jVar12, jm0.j<com.disney.wdpro.park.dashboard.k> jVar13, jm0.j<Optional<com.disney.wdpro.dash.dash_secure.k>> jVar14) {
        this.module = n1Var;
        this.cardsProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.performanceTrackingUtilProvider = jVar4;
        this.tutorialUtilsProvider = jVar5;
        this.appLifecycleStateProvider = jVar6;
        this.brazeHelperProvider = jVar7;
        this.analyticsUtilProvider = jVar8;
        this.dashboardHeaderDelegateProvider = jVar9;
        this.coroutineDispatcherProvider = jVar10;
        this.userEventManagerProvider = jVar11;
        this.videoPlayerDelegateProvider = jVar12;
        this.dashboardSourcesProvider = jVar13;
        this.dashSecureManagerProvider = jVar14;
    }

    public static g2 a(n1 n1Var, jm0.j<com.disney.wdpro.park.dashboard.i> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.dash.couchbase.t> jVar4, jm0.j<com.disney.wdpro.park.tutorial.p> jVar5, jm0.j<com.disney.wdpro.dash.couchbase.d> jVar6, jm0.j<com.disney.wdpro.park.braze.c> jVar7, jm0.j<com.disney.wdpro.park.analytics.f> jVar8, jm0.j<com.disney.wdpro.park.dashboard.sources.g> jVar9, jm0.j<kotlinx.coroutines.l0> jVar10, jm0.j<com.disney.wdpro.dash.userEvent.h> jVar11, jm0.j<com.disney.wdpro.support.video.a0> jVar12, jm0.j<com.disney.wdpro.park.dashboard.k> jVar13, jm0.j<Optional<com.disney.wdpro.dash.dash_secure.k>> jVar14) {
        return new g2(n1Var, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14);
    }

    public static androidx.lifecycle.r1 c(n1 n1Var, com.disney.wdpro.park.dashboard.i iVar, com.disney.wdpro.analytics.k kVar, AuthenticationManager authenticationManager, com.disney.wdpro.dash.couchbase.t tVar, com.disney.wdpro.park.tutorial.p pVar, com.disney.wdpro.dash.couchbase.d dVar, com.disney.wdpro.park.braze.c cVar, com.disney.wdpro.park.analytics.f fVar, Provider<com.disney.wdpro.park.dashboard.sources.g> provider, kotlinx.coroutines.l0 l0Var, com.disney.wdpro.dash.userEvent.h hVar, com.disney.wdpro.support.video.a0 a0Var, com.disney.wdpro.park.dashboard.k kVar2, Optional<com.disney.wdpro.dash.dash_secure.k> optional) {
        return (androidx.lifecycle.r1) jm0.i.e(n1Var.R(iVar, kVar, authenticationManager, tVar, pVar, dVar, cVar, fVar, provider, l0Var, hVar, a0Var, kVar2, optional));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.r1 get() {
        return c(this.module, (com.disney.wdpro.park.dashboard.i) this.cardsProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (com.disney.wdpro.dash.couchbase.t) this.performanceTrackingUtilProvider.get(), (com.disney.wdpro.park.tutorial.p) this.tutorialUtilsProvider.get(), (com.disney.wdpro.dash.couchbase.d) this.appLifecycleStateProvider.get(), (com.disney.wdpro.park.braze.c) this.brazeHelperProvider.get(), (com.disney.wdpro.park.analytics.f) this.analyticsUtilProvider.get(), this.dashboardHeaderDelegateProvider, (kotlinx.coroutines.l0) this.coroutineDispatcherProvider.get(), (com.disney.wdpro.dash.userEvent.h) this.userEventManagerProvider.get(), (com.disney.wdpro.support.video.a0) this.videoPlayerDelegateProvider.get(), (com.disney.wdpro.park.dashboard.k) this.dashboardSourcesProvider.get(), (Optional) this.dashSecureManagerProvider.get());
    }
}
