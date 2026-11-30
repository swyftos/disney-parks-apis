package com.disney.wdpro.park.morescreen.viewmodels;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.park.dashboard.i;
import com.disney.wdpro.park.helpers.h;
import com.disney.wdpro.park.hubcampaign.HubCampaignUserPreferencesManager;
import com.disney.wdpro.park.o6;
import com.disney.wdpro.support.badging.u;
import jm0.j;
import kotlinx.coroutines.l0;
import oo.q;

/* JADX INFO: loaded from: classes22.dex */
public final class f implements jm0.e<e> {
    private final j<k> analyticsHelperProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<u> badgeCounterViewModelProvider;
    private final j<com.disney.wdpro.park.braze.c> brazeHelperProvider;
    private final j<i> dashboardProvider;
    private final j<oo.j> experienceRepositoryProvider;
    private final j<zm.a> featureFlagDataHandlerProvider;
    private final j<q> finderConfigurationRepositoryProvider;
    private final j<h> healthCheckStateHelperProvider;
    private final j<HubCampaignUserPreferencesManager> hubCampaignUserPreferencesManagerProvider;
    private final j<l0> ioDispatcherProvider;
    private final j<l0> mainDispatcherProvider;
    private final j<r40.a> moreFeatureItemsProvider;
    private final j<com.disney.wdpro.park.morescreen.e> photoPassManagerProvider;
    private final j<o6> profileParksProvider;

    private f(j<AuthenticationManager> jVar, j<k> jVar2, j<u> jVar3, j<com.disney.wdpro.park.morescreen.e> jVar4, j<i> jVar5, j<r40.a> jVar6, j<q> jVar7, j<h> jVar8, j<HubCampaignUserPreferencesManager> jVar9, j<o6> jVar10, j<oo.j> jVar11, j<com.disney.wdpro.park.braze.c> jVar12, j<l0> jVar13, j<l0> jVar14, j<zm.a> jVar15) {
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

    public static f a(j<AuthenticationManager> jVar, j<k> jVar2, j<u> jVar3, j<com.disney.wdpro.park.morescreen.e> jVar4, j<i> jVar5, j<r40.a> jVar6, j<q> jVar7, j<h> jVar8, j<HubCampaignUserPreferencesManager> jVar9, j<o6> jVar10, j<oo.j> jVar11, j<com.disney.wdpro.park.braze.c> jVar12, j<l0> jVar13, j<l0> jVar14, j<zm.a> jVar15) {
        return new f(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15);
    }

    public static e c(AuthenticationManager authenticationManager, k kVar, u uVar, com.disney.wdpro.park.morescreen.e eVar, i iVar, r40.a aVar, q qVar, h hVar, HubCampaignUserPreferencesManager hubCampaignUserPreferencesManager, o6 o6Var, oo.j jVar, com.disney.wdpro.park.braze.c cVar, l0 l0Var, l0 l0Var2) {
        return new e(authenticationManager, kVar, uVar, eVar, iVar, aVar, qVar, hVar, hubCampaignUserPreferencesManager, o6Var, jVar, cVar, l0Var, l0Var2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        e eVarC = c((AuthenticationManager) this.authenticationManagerProvider.get(), (k) this.analyticsHelperProvider.get(), (u) this.badgeCounterViewModelProvider.get(), (com.disney.wdpro.park.morescreen.e) this.photoPassManagerProvider.get(), (i) this.dashboardProvider.get(), (r40.a) this.moreFeatureItemsProvider.get(), (q) this.finderConfigurationRepositoryProvider.get(), (h) this.healthCheckStateHelperProvider.get(), (HubCampaignUserPreferencesManager) this.hubCampaignUserPreferencesManagerProvider.get(), (o6) this.profileParksProvider.get(), (oo.j) this.experienceRepositoryProvider.get(), (com.disney.wdpro.park.braze.c) this.brazeHelperProvider.get(), (l0) this.ioDispatcherProvider.get(), (l0) this.mainDispatcherProvider.get());
        g.a(eVarC, (zm.a) this.featureFlagDataHandlerProvider.get());
        return eVarC;
    }
}
