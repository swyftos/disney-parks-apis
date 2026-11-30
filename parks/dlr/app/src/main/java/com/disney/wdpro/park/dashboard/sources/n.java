package com.disney.wdpro.park.dashboard.sources;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.profile_ui.manager.ProfileManager;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class n implements tk0.e<k> {
    private final tk0.j<com.disney.wdpro.park.analytics.f> analyticsUtilProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authMgrProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<kotlinx.coroutines.l0> coroutineDispatcherProvider;
    private final tk0.j<LiveConfigurations> liveConfigurationsProvider;
    private final tk0.j<com.disney.wdpro.support.util.v> mediaTypeUtilProvider;
    private final tk0.j<com.disney.wdpro.dash.couchbase.o> parkLibLocalizationUtilsProvider;
    private final tk0.j<ProfileManager> profileManagerProvider;
    private final tk0.j<com.disney.wdpro.park.dashboard.utils.e> themeableHeaderNewRelicHelperProvider;
    private final tk0.j<com.disney.wdpro.park.dashboard.utils.g> themeableHeaderRepositoryOrchestratorProvider;

    private n(tk0.j<Context> jVar, tk0.j<ProfileManager> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.park.dashboard.utils.g> jVar4, tk0.j<com.disney.wdpro.support.util.v> jVar5, tk0.j<com.disney.wdpro.park.analytics.f> jVar6, tk0.j<kotlinx.coroutines.l0> jVar7, tk0.j<com.disney.wdpro.park.dashboard.utils.e> jVar8, tk0.j<LiveConfigurations> jVar9, tk0.j<com.disney.wdpro.dash.couchbase.o> jVar10) {
        this.contextProvider = jVar;
        this.profileManagerProvider = jVar2;
        this.authMgrProvider = jVar3;
        this.themeableHeaderRepositoryOrchestratorProvider = jVar4;
        this.mediaTypeUtilProvider = jVar5;
        this.analyticsUtilProvider = jVar6;
        this.coroutineDispatcherProvider = jVar7;
        this.themeableHeaderNewRelicHelperProvider = jVar8;
        this.liveConfigurationsProvider = jVar9;
        this.parkLibLocalizationUtilsProvider = jVar10;
    }

    public static n a(tk0.j<Context> jVar, tk0.j<ProfileManager> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.park.dashboard.utils.g> jVar4, tk0.j<com.disney.wdpro.support.util.v> jVar5, tk0.j<com.disney.wdpro.park.analytics.f> jVar6, tk0.j<kotlinx.coroutines.l0> jVar7, tk0.j<com.disney.wdpro.park.dashboard.utils.e> jVar8, tk0.j<LiveConfigurations> jVar9, tk0.j<com.disney.wdpro.dash.couchbase.o> jVar10) {
        return new n(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static k c(Context context, ProfileManager profileManager, com.disney.wdpro.httpclient.authentication.f fVar, com.disney.wdpro.park.dashboard.utils.g gVar, com.disney.wdpro.support.util.v vVar, com.disney.wdpro.park.analytics.f fVar2, kotlinx.coroutines.l0 l0Var, com.disney.wdpro.park.dashboard.utils.e eVar, LiveConfigurations liveConfigurations, com.disney.wdpro.dash.couchbase.o oVar) {
        return new k(context, profileManager, fVar, gVar, vVar, fVar2, l0Var, eVar, liveConfigurations, oVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public k get() {
        return c((Context) this.contextProvider.get(), (ProfileManager) this.profileManagerProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authMgrProvider.get(), (com.disney.wdpro.park.dashboard.utils.g) this.themeableHeaderRepositoryOrchestratorProvider.get(), (com.disney.wdpro.support.util.v) this.mediaTypeUtilProvider.get(), (com.disney.wdpro.park.analytics.f) this.analyticsUtilProvider.get(), (kotlinx.coroutines.l0) this.coroutineDispatcherProvider.get(), (com.disney.wdpro.park.dashboard.utils.e) this.themeableHeaderNewRelicHelperProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (com.disney.wdpro.dash.couchbase.o) this.parkLibLocalizationUtilsProvider.get());
    }
}
