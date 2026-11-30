package com.disney.wdpro.park.dashboard.sources;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;

/* JADX INFO: loaded from: classes22.dex */
public final class l implements jm0.e<i> {
    private final jm0.j<com.disney.wdpro.park.analytics.f> analyticsUtilProvider;
    private final jm0.j<AuthenticationManager> authMgrProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<kotlinx.coroutines.l0> coroutineDispatcherProvider;
    private final jm0.j<LiveConfigurations> liveConfigurationsProvider;
    private final jm0.j<com.disney.wdpro.support.util.w> mediaTypeUtilProvider;
    private final jm0.j<com.disney.wdpro.dash.couchbase.o> parkLibLocalizationUtilsProvider;
    private final jm0.j<ProfileManager> profileManagerProvider;
    private final jm0.j<com.disney.wdpro.park.dashboard.utils.c> themeableHeaderNewRelicHelperProvider;
    private final jm0.j<com.disney.wdpro.park.dashboard.utils.e> themeableHeaderRepositoryOrchestratorProvider;

    private l(jm0.j<Context> jVar, jm0.j<ProfileManager> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.park.dashboard.utils.e> jVar4, jm0.j<com.disney.wdpro.support.util.w> jVar5, jm0.j<com.disney.wdpro.park.analytics.f> jVar6, jm0.j<kotlinx.coroutines.l0> jVar7, jm0.j<com.disney.wdpro.park.dashboard.utils.c> jVar8, jm0.j<LiveConfigurations> jVar9, jm0.j<com.disney.wdpro.dash.couchbase.o> jVar10) {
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

    public static l a(jm0.j<Context> jVar, jm0.j<ProfileManager> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.park.dashboard.utils.e> jVar4, jm0.j<com.disney.wdpro.support.util.w> jVar5, jm0.j<com.disney.wdpro.park.analytics.f> jVar6, jm0.j<kotlinx.coroutines.l0> jVar7, jm0.j<com.disney.wdpro.park.dashboard.utils.c> jVar8, jm0.j<LiveConfigurations> jVar9, jm0.j<com.disney.wdpro.dash.couchbase.o> jVar10) {
        return new l(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static i c(Context context, ProfileManager profileManager, AuthenticationManager authenticationManager, com.disney.wdpro.park.dashboard.utils.e eVar, com.disney.wdpro.support.util.w wVar, com.disney.wdpro.park.analytics.f fVar, kotlinx.coroutines.l0 l0Var, com.disney.wdpro.park.dashboard.utils.c cVar, LiveConfigurations liveConfigurations, com.disney.wdpro.dash.couchbase.o oVar) {
        return new i(context, profileManager, authenticationManager, eVar, wVar, fVar, l0Var, cVar, liveConfigurations, oVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        return c((Context) this.contextProvider.get(), (ProfileManager) this.profileManagerProvider.get(), (AuthenticationManager) this.authMgrProvider.get(), (com.disney.wdpro.park.dashboard.utils.e) this.themeableHeaderRepositoryOrchestratorProvider.get(), (com.disney.wdpro.support.util.w) this.mediaTypeUtilProvider.get(), (com.disney.wdpro.park.analytics.f) this.analyticsUtilProvider.get(), (kotlinx.coroutines.l0) this.coroutineDispatcherProvider.get(), (com.disney.wdpro.park.dashboard.utils.c) this.themeableHeaderNewRelicHelperProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (com.disney.wdpro.dash.couchbase.o) this.parkLibLocalizationUtilsProvider.get());
    }
}
