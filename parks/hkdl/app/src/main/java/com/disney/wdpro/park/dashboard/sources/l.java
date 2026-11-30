package com.disney.wdpro.park.dashboard.sources;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class l implements dl0.e<i> {
    private final dl0.j<com.disney.wdpro.park.analytics.f> analyticsUtilProvider;
    private final dl0.j<AuthenticationManager> authMgrProvider;
    private final dl0.j<Context> contextProvider;
    private final dl0.j<l0> coroutineDispatcherProvider;
    private final dl0.j<LiveConfigurations> liveConfigurationsProvider;
    private final dl0.j<v80.t> mediaTypeUtilProvider;
    private final dl0.j<ep.q> parkLibLocalizationUtilsProvider;
    private final dl0.j<ProfileManager> profileManagerProvider;
    private final dl0.j<q10.c> themeableHeaderNewRelicHelperProvider;
    private final dl0.j<q10.e> themeableHeaderRepositoryOrchestratorProvider;

    private l(dl0.j<Context> jVar, dl0.j<ProfileManager> jVar2, dl0.j<AuthenticationManager> jVar3, dl0.j<q10.e> jVar4, dl0.j<v80.t> jVar5, dl0.j<com.disney.wdpro.park.analytics.f> jVar6, dl0.j<l0> jVar7, dl0.j<q10.c> jVar8, dl0.j<LiveConfigurations> jVar9, dl0.j<ep.q> jVar10) {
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

    public static l a(dl0.j<Context> jVar, dl0.j<ProfileManager> jVar2, dl0.j<AuthenticationManager> jVar3, dl0.j<q10.e> jVar4, dl0.j<v80.t> jVar5, dl0.j<com.disney.wdpro.park.analytics.f> jVar6, dl0.j<l0> jVar7, dl0.j<q10.c> jVar8, dl0.j<LiveConfigurations> jVar9, dl0.j<ep.q> jVar10) {
        return new l(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static i c(Context context, ProfileManager profileManager, AuthenticationManager authenticationManager, q10.e eVar, v80.t tVar, com.disney.wdpro.park.analytics.f fVar, l0 l0Var, q10.c cVar, LiveConfigurations liveConfigurations, ep.q qVar) {
        return new i(context, profileManager, authenticationManager, eVar, tVar, fVar, l0Var, cVar, liveConfigurations, qVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        return c((Context) this.contextProvider.get(), (ProfileManager) this.profileManagerProvider.get(), (AuthenticationManager) this.authMgrProvider.get(), (q10.e) this.themeableHeaderRepositoryOrchestratorProvider.get(), (v80.t) this.mediaTypeUtilProvider.get(), (com.disney.wdpro.park.analytics.f) this.analyticsUtilProvider.get(), (l0) this.coroutineDispatcherProvider.get(), (q10.c) this.themeableHeaderNewRelicHelperProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (ep.q) this.parkLibLocalizationUtilsProvider.get());
    }
}
