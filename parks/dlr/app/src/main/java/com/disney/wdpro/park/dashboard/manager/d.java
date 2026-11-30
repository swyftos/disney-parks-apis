package com.disney.wdpro.park.dashboard.manager;

import android.content.Context;
import com.disney.wdpro.commons.monitor.l;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.dash.couchbase.t;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class d implements tk0.e<c> {
    private final tk0.j<com.disney.wdpro.park.analytics.f> analyticsUtilProvider;
    private final tk0.j<com.disney.wdpro.park.analytics.i> appInstanceIdProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.park.dashboard.h> diskCacheProvider;
    private final tk0.j<a40.b> lobOffersApiClientProvider;
    private final tk0.j<l> locationMonitorProvider;
    private final tk0.j<com.disney.wdpro.commons.k> mapConfigurationProvider;
    private final tk0.j<e> mobileOrderManagerProvider;
    private final tk0.j<j> packageUtilsWrapperProvider;
    private final tk0.j<n> parkAppConfigurationProvider;
    private final tk0.j<t> performanceTrackingUtilProvider;
    private final tk0.j<com.disney.wdpro.commons.h> ticketSalesAvailabilityProvider;

    private d(tk0.j<a40.b> jVar, tk0.j<e> jVar2, tk0.j<l> jVar3, tk0.j<n> jVar4, tk0.j<com.disney.wdpro.commons.k> jVar5, tk0.j<j> jVar6, tk0.j<Context> jVar7, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar8, tk0.j<com.disney.wdpro.commons.h> jVar9, tk0.j<com.disney.wdpro.park.analytics.i> jVar10, tk0.j<t> jVar11, tk0.j<com.disney.wdpro.park.dashboard.h> jVar12, tk0.j<com.disney.wdpro.park.analytics.f> jVar13) {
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

    public static d a(tk0.j<a40.b> jVar, tk0.j<e> jVar2, tk0.j<l> jVar3, tk0.j<n> jVar4, tk0.j<com.disney.wdpro.commons.k> jVar5, tk0.j<j> jVar6, tk0.j<Context> jVar7, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar8, tk0.j<com.disney.wdpro.commons.h> jVar9, tk0.j<com.disney.wdpro.park.analytics.i> jVar10, tk0.j<t> jVar11, tk0.j<com.disney.wdpro.park.dashboard.h> jVar12, tk0.j<com.disney.wdpro.park.analytics.f> jVar13) {
        return new d(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static c c(a40.b bVar, e eVar, l lVar, n nVar, com.disney.wdpro.commons.k kVar, j jVar, Context context, com.disney.wdpro.httpclient.authentication.f fVar, com.disney.wdpro.commons.h hVar, com.disney.wdpro.park.analytics.i iVar, t tVar, com.disney.wdpro.park.dashboard.h hVar2, com.disney.wdpro.park.analytics.f fVar2) {
        return new c(bVar, eVar, lVar, nVar, kVar, jVar, context, fVar, hVar, iVar, tVar, hVar2, fVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((a40.b) this.lobOffersApiClientProvider.get(), (e) this.mobileOrderManagerProvider.get(), (l) this.locationMonitorProvider.get(), (n) this.parkAppConfigurationProvider.get(), (com.disney.wdpro.commons.k) this.mapConfigurationProvider.get(), (j) this.packageUtilsWrapperProvider.get(), (Context) this.contextProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (com.disney.wdpro.commons.h) this.ticketSalesAvailabilityProvider.get(), (com.disney.wdpro.park.analytics.i) this.appInstanceIdProvider.get(), (t) this.performanceTrackingUtilProvider.get(), (com.disney.wdpro.park.dashboard.h) this.diskCacheProvider.get(), (com.disney.wdpro.park.analytics.f) this.analyticsUtilProvider.get());
    }
}
