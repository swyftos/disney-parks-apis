package com.disney.wdpro.park.dashboard.manager;

import android.content.Context;
import com.disney.wdpro.commons.k;
import com.disney.wdpro.commons.monitor.l;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.dash.couchbase.t;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;

/* JADX INFO: loaded from: classes22.dex */
public final class c implements jm0.e<b> {
    private final jm0.j<com.disney.wdpro.park.analytics.f> analyticsUtilProvider;
    private final jm0.j<com.disney.wdpro.park.analytics.i> appInstanceIdProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.park.dashboard.h> diskCacheProvider;
    private final jm0.j<o40.b> lobOffersApiClientProvider;
    private final jm0.j<l> locationMonitorProvider;
    private final jm0.j<k> mapConfigurationProvider;
    private final jm0.j<d> mobileOrderManagerProvider;
    private final jm0.j<i> packageUtilsWrapperProvider;
    private final jm0.j<n> parkAppConfigurationProvider;
    private final jm0.j<t> performanceTrackingUtilProvider;
    private final jm0.j<com.disney.wdpro.commons.h> ticketSalesAvailabilityProvider;

    private c(jm0.j<o40.b> jVar, jm0.j<d> jVar2, jm0.j<l> jVar3, jm0.j<n> jVar4, jm0.j<k> jVar5, jm0.j<i> jVar6, jm0.j<Context> jVar7, jm0.j<AuthenticationManager> jVar8, jm0.j<com.disney.wdpro.commons.h> jVar9, jm0.j<com.disney.wdpro.park.analytics.i> jVar10, jm0.j<t> jVar11, jm0.j<com.disney.wdpro.park.dashboard.h> jVar12, jm0.j<com.disney.wdpro.park.analytics.f> jVar13) {
        this.lobOffersApiClientProvider = jVar;
        this.mobileOrderManagerProvider = jVar2;
        this.locationMonitorProvider = jVar3;
        this.parkAppConfigurationProvider = jVar4;
        this.mapConfigurationProvider = jVar5;
        this.packageUtilsWrapperProvider = jVar6;
        this.contextProvider = jVar7;
        this.authenticationManagerProvider = jVar8;
        this.ticketSalesAvailabilityProvider = jVar9;
        this.appInstanceIdProvider = jVar10;
        this.performanceTrackingUtilProvider = jVar11;
        this.diskCacheProvider = jVar12;
        this.analyticsUtilProvider = jVar13;
    }

    public static c a(jm0.j<o40.b> jVar, jm0.j<d> jVar2, jm0.j<l> jVar3, jm0.j<n> jVar4, jm0.j<k> jVar5, jm0.j<i> jVar6, jm0.j<Context> jVar7, jm0.j<AuthenticationManager> jVar8, jm0.j<com.disney.wdpro.commons.h> jVar9, jm0.j<com.disney.wdpro.park.analytics.i> jVar10, jm0.j<t> jVar11, jm0.j<com.disney.wdpro.park.dashboard.h> jVar12, jm0.j<com.disney.wdpro.park.analytics.f> jVar13) {
        return new c(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static b c(o40.b bVar, d dVar, l lVar, n nVar, k kVar, i iVar, Context context, AuthenticationManager authenticationManager, com.disney.wdpro.commons.h hVar, com.disney.wdpro.park.analytics.i iVar2, t tVar, com.disney.wdpro.park.dashboard.h hVar2, com.disney.wdpro.park.analytics.f fVar) {
        return new b(bVar, dVar, lVar, nVar, kVar, iVar, context, authenticationManager, hVar, iVar2, tVar, hVar2, fVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((o40.b) this.lobOffersApiClientProvider.get(), (d) this.mobileOrderManagerProvider.get(), (l) this.locationMonitorProvider.get(), (n) this.parkAppConfigurationProvider.get(), (k) this.mapConfigurationProvider.get(), (i) this.packageUtilsWrapperProvider.get(), (Context) this.contextProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (com.disney.wdpro.commons.h) this.ticketSalesAvailabilityProvider.get(), (com.disney.wdpro.park.analytics.i) this.appInstanceIdProvider.get(), (t) this.performanceTrackingUtilProvider.get(), (com.disney.wdpro.park.dashboard.h) this.diskCacheProvider.get(), (com.disney.wdpro.park.analytics.f) this.analyticsUtilProvider.get());
    }
}
