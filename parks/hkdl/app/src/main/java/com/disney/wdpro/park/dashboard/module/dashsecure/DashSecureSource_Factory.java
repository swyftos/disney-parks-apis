package com.disney.wdpro.park.dashboard.module.dashsecure;

import com.disney.wdpro.dash.dash_secure.h;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.park.analytics.i;
import dl0.e;
import dl0.j;
import ep.m;
import ep.w;
import java.util.Optional;
import java.util.concurrent.ScheduledExecutorService;
import kp.d;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class DashSecureSource_Factory implements e<DashSecureSource> {
    private final j<i> appInstanceIdProvider;
    private final j<bp.a> appVersionUtilsProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<d> cbAuthStorageProvider;
    private final j<n> crashHelperProvider;
    private final j<com.disney.wdpro.dash.dash_secure.b> dashSecureConfigProvider;
    private final j<hp.i<DashSecureConfigDto>> dashSecureConfigPublicDaoProvider;
    private final j<Optional<h>> dashSecureManagerProvider;
    private final j<m10.h> dashboardCacheProvider;
    private final j<m> dbManagerProvider;
    private final j<ScheduledExecutorService> executorServiceProvider;
    private final j<g50.a> premierBannerApiProvider;
    private final j<w> publicDBProvider;
    private final j<w> semiPrivateDBProvider;

    private DashSecureSource_Factory(j<w> jVar, j<w> jVar2, j<bp.a> jVar3, j<i> jVar4, j<Optional<h>> jVar5, j<m> jVar6, j<com.disney.wdpro.dash.dash_secure.b> jVar7, j<AuthenticationManager> jVar8, j<hp.i<DashSecureConfigDto>> jVar9, j<m10.h> jVar10, j<n> jVar11, j<g50.a> jVar12, j<d> jVar13, j<ScheduledExecutorService> jVar14) {
        this.publicDBProvider = jVar;
        this.semiPrivateDBProvider = jVar2;
        this.appVersionUtilsProvider = jVar3;
        this.appInstanceIdProvider = jVar4;
        this.dashSecureManagerProvider = jVar5;
        this.dbManagerProvider = jVar6;
        this.dashSecureConfigProvider = jVar7;
        this.authenticationManagerProvider = jVar8;
        this.dashSecureConfigPublicDaoProvider = jVar9;
        this.dashboardCacheProvider = jVar10;
        this.crashHelperProvider = jVar11;
        this.premierBannerApiProvider = jVar12;
        this.cbAuthStorageProvider = jVar13;
        this.executorServiceProvider = jVar14;
    }

    public static DashSecureSource_Factory create(j<w> jVar, j<w> jVar2, j<bp.a> jVar3, j<i> jVar4, j<Optional<h>> jVar5, j<m> jVar6, j<com.disney.wdpro.dash.dash_secure.b> jVar7, j<AuthenticationManager> jVar8, j<hp.i<DashSecureConfigDto>> jVar9, j<m10.h> jVar10, j<n> jVar11, j<g50.a> jVar12, j<d> jVar13, j<ScheduledExecutorService> jVar14) {
        return new DashSecureSource_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14);
    }

    public static DashSecureSource newInstance(w wVar, w wVar2, bp.a aVar, i iVar, Optional<h> optional, m mVar, com.disney.wdpro.dash.dash_secure.b bVar, AuthenticationManager authenticationManager, hp.i<DashSecureConfigDto> iVar2, m10.h hVar, n nVar, g50.a aVar2, d dVar, ScheduledExecutorService scheduledExecutorService) {
        return new DashSecureSource(wVar, wVar2, aVar, iVar, optional, mVar, bVar, authenticationManager, iVar2, hVar, nVar, aVar2, dVar, scheduledExecutorService);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DashSecureSource m292get() {
        return newInstance((w) this.publicDBProvider.get(), (w) this.semiPrivateDBProvider.get(), (bp.a) this.appVersionUtilsProvider.get(), (i) this.appInstanceIdProvider.get(), (Optional) this.dashSecureManagerProvider.get(), (m) this.dbManagerProvider.get(), (com.disney.wdpro.dash.dash_secure.b) this.dashSecureConfigProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (hp.i) this.dashSecureConfigPublicDaoProvider.get(), (m10.h) this.dashboardCacheProvider.get(), (n) this.crashHelperProvider.get(), (g50.a) this.premierBannerApiProvider.get(), (d) this.cbAuthStorageProvider.get(), (ScheduledExecutorService) this.executorServiceProvider.get());
    }
}
