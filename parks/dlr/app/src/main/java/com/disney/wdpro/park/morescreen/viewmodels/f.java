package com.disney.wdpro.park.morescreen.viewmodels;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.park.dashboard.i;
import com.disney.wdpro.park.helpers.h;
import com.disney.wdpro.park.hubcampaign.HubCampaignUserPreferencesManager;
import com.disney.wdpro.park.p6;
import com.disney.wdpro.support.badging.u;
import kotlinx.coroutines.l0;
import tk0.j;
import yn.p;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class f implements tk0.e<e> {
    private final j<k> analyticsHelperProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<u> badgeCounterViewModelProvider;
    private final j<com.disney.wdpro.park.braze.c> brazeHelperProvider;
    private final j<i> dashboardProvider;
    private final j<yn.i> experienceRepositoryProvider;
    private final j<gm.a> featureFlagDataHandlerProvider;
    private final j<p> finderConfigurationRepositoryProvider;
    private final j<h> healthCheckStateHelperProvider;
    private final j<HubCampaignUserPreferencesManager> hubCampaignUserPreferencesManagerProvider;
    private final j<l0> ioDispatcherProvider;
    private final j<l0> mainDispatcherProvider;
    private final j<d40.a> moreFeatureItemsProvider;
    private final j<com.disney.wdpro.park.morescreen.e> photoPassManagerProvider;
    private final j<p6> profileParksProvider;

    private f(j<com.disney.wdpro.httpclient.authentication.f> jVar, j<k> jVar2, j<u> jVar3, j<com.disney.wdpro.park.morescreen.e> jVar4, j<i> jVar5, j<d40.a> jVar6, j<p> jVar7, j<h> jVar8, j<HubCampaignUserPreferencesManager> jVar9, j<p6> jVar10, j<yn.i> jVar11, j<com.disney.wdpro.park.braze.c> jVar12, j<l0> jVar13, j<l0> jVar14, j<gm.a> jVar15) {
        this.authenticationManagerProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.badgeCounterViewModelProvider = jVar3;
        this.photoPassManagerProvider = jVar4;
        this.dashboardProvider = jVar5;
        this.moreFeatureItemsProvider = jVar6;
        this.finderConfigurationRepositoryProvider = jVar7;
        this.healthCheckStateHelperProvider = jVar8;
        this.hubCampaignUserPreferencesManagerProvider = jVar9;
        this.profileParksProvider = jVar10;
        this.experienceRepositoryProvider = jVar11;
        this.brazeHelperProvider = jVar12;
        this.ioDispatcherProvider = jVar13;
        this.mainDispatcherProvider = jVar14;
        this.featureFlagDataHandlerProvider = jVar15;
    }

    public static f a(j<com.disney.wdpro.httpclient.authentication.f> jVar, j<k> jVar2, j<u> jVar3, j<com.disney.wdpro.park.morescreen.e> jVar4, j<i> jVar5, j<d40.a> jVar6, j<p> jVar7, j<h> jVar8, j<HubCampaignUserPreferencesManager> jVar9, j<p6> jVar10, j<yn.i> jVar11, j<com.disney.wdpro.park.braze.c> jVar12, j<l0> jVar13, j<l0> jVar14, j<gm.a> jVar15) {
        return new f(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15);
    }

    public static e c(com.disney.wdpro.httpclient.authentication.f fVar, k kVar, u uVar, com.disney.wdpro.park.morescreen.e eVar, i iVar, d40.a aVar, p pVar, h hVar, HubCampaignUserPreferencesManager hubCampaignUserPreferencesManager, p6 p6Var, yn.i iVar2, com.disney.wdpro.park.braze.c cVar, l0 l0Var, l0 l0Var2) {
        return new e(fVar, kVar, uVar, eVar, iVar, aVar, pVar, hVar, hubCampaignUserPreferencesManager, p6Var, iVar2, cVar, l0Var, l0Var2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        e eVarC = c((com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (k) this.analyticsHelperProvider.get(), (u) this.badgeCounterViewModelProvider.get(), (com.disney.wdpro.park.morescreen.e) this.photoPassManagerProvider.get(), (i) this.dashboardProvider.get(), (d40.a) this.moreFeatureItemsProvider.get(), (p) this.finderConfigurationRepositoryProvider.get(), (h) this.healthCheckStateHelperProvider.get(), (HubCampaignUserPreferencesManager) this.hubCampaignUserPreferencesManagerProvider.get(), (p6) this.profileParksProvider.get(), (yn.i) this.experienceRepositoryProvider.get(), (com.disney.wdpro.park.braze.c) this.brazeHelperProvider.get(), (l0) this.ioDispatcherProvider.get(), (l0) this.mainDispatcherProvider.get());
        g.a(eVarC, (gm.a) this.featureFlagDataHandlerProvider.get());
        return eVarC;
    }
}
