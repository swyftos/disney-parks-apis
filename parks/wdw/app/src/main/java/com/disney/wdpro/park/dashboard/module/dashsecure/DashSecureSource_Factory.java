package com.disney.wdpro.park.dashboard.module.dashsecure;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.dash.couchbase.m;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.dash.dash_secure.k;
import com.disney.wdpro.dash.util.d;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.park.analytics.i;
import com.disney.wdpro.park.dashboard.h;
import com.disney.wdpro.recommender.domain.home_banner.premier.RecommenderHomePremierBannerRepository;
import java.util.Optional;
import java.util.concurrent.ScheduledExecutorService;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes22.dex */
public final class DashSecureSource_Factory implements e<DashSecureSource> {
    private final j<i> appInstanceIdProvider;
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<d> cbAuthStorageProvider;
    private final j<o> crashHelperProvider;
    private final j<com.disney.wdpro.dash.dash_secure.e> dashSecureConfigProvider;
    private final j<com.disney.wdpro.dash.dao.j<DashSecureConfigDto>> dashSecureConfigPublicDaoProvider;
    private final j<Optional<k>> dashSecureManagerProvider;
    private final j<h> dashboardCacheProvider;
    private final j<m> dbManagerProvider;
    private final j<ScheduledExecutorService> executorServiceProvider;
    private final j<RecommenderHomePremierBannerRepository> premierBannerApiProvider;
    private final j<w> publicDBProvider;
    private final j<w> semiPrivateDBProvider;

    private DashSecureSource_Factory(j<w> jVar, j<w> jVar2, j<com.disney.wdpro.commons.utils.a> jVar3, j<i> jVar4, j<Optional<k>> jVar5, j<m> jVar6, j<com.disney.wdpro.dash.dash_secure.e> jVar7, j<AuthenticationManager> jVar8, j<com.disney.wdpro.dash.dao.j<DashSecureConfigDto>> jVar9, j<h> jVar10, j<o> jVar11, j<RecommenderHomePremierBannerRepository> jVar12, j<d> jVar13, j<ScheduledExecutorService> jVar14) {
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

    public static DashSecureSource_Factory create(j<w> jVar, j<w> jVar2, j<com.disney.wdpro.commons.utils.a> jVar3, j<i> jVar4, j<Optional<k>> jVar5, j<m> jVar6, j<com.disney.wdpro.dash.dash_secure.e> jVar7, j<AuthenticationManager> jVar8, j<com.disney.wdpro.dash.dao.j<DashSecureConfigDto>> jVar9, j<h> jVar10, j<o> jVar11, j<RecommenderHomePremierBannerRepository> jVar12, j<d> jVar13, j<ScheduledExecutorService> jVar14) {
        return new DashSecureSource_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14);
    }

    public static DashSecureSource newInstance(w wVar, w wVar2, com.disney.wdpro.commons.utils.a aVar, i iVar, Optional<k> optional, m mVar, com.disney.wdpro.dash.dash_secure.e eVar, AuthenticationManager authenticationManager, com.disney.wdpro.dash.dao.j<DashSecureConfigDto> jVar, h hVar, o oVar, RecommenderHomePremierBannerRepository recommenderHomePremierBannerRepository, d dVar, ScheduledExecutorService scheduledExecutorService) {
        return new DashSecureSource(wVar, wVar2, aVar, iVar, optional, mVar, eVar, authenticationManager, jVar, hVar, oVar, recommenderHomePremierBannerRepository, dVar, scheduledExecutorService);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DashSecureSource m4get() {
        return newInstance((w) this.publicDBProvider.get(), (w) this.semiPrivateDBProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (i) this.appInstanceIdProvider.get(), (Optional) this.dashSecureManagerProvider.get(), (m) this.dbManagerProvider.get(), (com.disney.wdpro.dash.dash_secure.e) this.dashSecureConfigProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (com.disney.wdpro.dash.dao.j) this.dashSecureConfigPublicDaoProvider.get(), (h) this.dashboardCacheProvider.get(), (o) this.crashHelperProvider.get(), (RecommenderHomePremierBannerRepository) this.premierBannerApiProvider.get(), (d) this.cbAuthStorageProvider.get(), (ScheduledExecutorService) this.executorServiceProvider.get());
    }
}
