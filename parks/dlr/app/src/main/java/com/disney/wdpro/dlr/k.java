package com.disney.wdpro.dlr;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient;
import com.disney.wdpro.ma.das.api.DasApi;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class k implements tk0.e<j> {
    private final tk0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<com.disney.wdpro.support.badging.u> badgeCounterViewModelProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<l0> coroutineDispatcherProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<DasApi> dasApiProvider;
    private final tk0.j<l> dlrNavigationEntriesProvider;
    private final tk0.j<kl.a> dynamicChatActivityProvider;
    private final tk0.j<yn.i> experienceRepositoryProvider;
    private final tk0.j<gm.a> featureFlagDataHandlerProvider;
    private final tk0.j<ItineraryCacheApiClient> itineraryCacheApiClientProvider;
    private final tk0.j<LiveConfigurations> liveConfigurationsProvider;
    private final tk0.j<yn.n> moreFeatureMenuRepositoryProvider;

    private k(tk0.j<Context> jVar, tk0.j<l> jVar2, tk0.j<LiveConfigurations> jVar3, tk0.j<com.disney.wdpro.commons.utils.a> jVar4, tk0.j<yn.n> jVar5, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar6, tk0.j<com.disney.wdpro.support.badging.u> jVar7, tk0.j<com.disney.wdpro.analytics.o> jVar8, tk0.j<DasApi> jVar9, tk0.j<ItineraryCacheApiClient> jVar10, tk0.j<yn.i> jVar11, tk0.j<l0> jVar12, tk0.j<kl.a> jVar13, tk0.j<gm.a> jVar14) {
        this.contextProvider = jVar;
        this.dlrNavigationEntriesProvider = jVar2;
        this.liveConfigurationsProvider = jVar3;
        this.appVersionUtilsProvider = jVar4;
        this.moreFeatureMenuRepositoryProvider = jVar5;
        this.authenticationManagerProvider = jVar6;
        this.badgeCounterViewModelProvider = jVar7;
        this.crashHelperProvider = jVar8;
        this.dasApiProvider = jVar9;
        this.itineraryCacheApiClientProvider = jVar10;
        this.experienceRepositoryProvider = jVar11;
        this.coroutineDispatcherProvider = jVar12;
        this.dynamicChatActivityProvider = jVar13;
        this.featureFlagDataHandlerProvider = jVar14;
    }

    public static k a(tk0.j<Context> jVar, tk0.j<l> jVar2, tk0.j<LiveConfigurations> jVar3, tk0.j<com.disney.wdpro.commons.utils.a> jVar4, tk0.j<yn.n> jVar5, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar6, tk0.j<com.disney.wdpro.support.badging.u> jVar7, tk0.j<com.disney.wdpro.analytics.o> jVar8, tk0.j<DasApi> jVar9, tk0.j<ItineraryCacheApiClient> jVar10, tk0.j<yn.i> jVar11, tk0.j<l0> jVar12, tk0.j<kl.a> jVar13, tk0.j<gm.a> jVar14) {
        return new k(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14);
    }

    public static j c(Context context, l lVar, LiveConfigurations liveConfigurations, com.disney.wdpro.commons.utils.a aVar, yn.n nVar, com.disney.wdpro.httpclient.authentication.f fVar, com.disney.wdpro.support.badging.u uVar, com.disney.wdpro.analytics.o oVar, DasApi dasApi, sk0.a<ItineraryCacheApiClient> aVar2, yn.i iVar, l0 l0Var, kl.a aVar3) {
        return new j(context, lVar, liveConfigurations, aVar, nVar, fVar, uVar, oVar, dasApi, aVar2, iVar, l0Var, aVar3);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public j get() {
        j jVarC = c((Context) this.contextProvider.get(), (l) this.dlrNavigationEntriesProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (yn.n) this.moreFeatureMenuRepositoryProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (com.disney.wdpro.support.badging.u) this.badgeCounterViewModelProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (DasApi) this.dasApiProvider.get(), tk0.d.c(this.itineraryCacheApiClientProvider), (yn.i) this.experienceRepositoryProvider.get(), (l0) this.coroutineDispatcherProvider.get(), (kl.a) this.dynamicChatActivityProvider.get());
        com.disney.wdpro.park.morescreen.d.a(jVarC, (gm.a) this.featureFlagDataHandlerProvider.get());
        return jVarC;
    }
}
