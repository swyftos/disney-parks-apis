package com.disney.wdpro.park.onetrust;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.identity.IdentityClient;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: classes22.dex */
public final class b implements jm0.e<a> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.commons.i18n.a> disneyLocaleProvider;
    private final jm0.j<IdentityClient> identityClientProvider;
    private final jm0.j<l0> ioDispatcherProvider;
    private final jm0.j<LiveConfigurations> liveConfigurationsProvider;
    private final jm0.j<z80.b> mapFeatureToggleProvider;
    private final jm0.j<a90.b> oneTrustFeatureToggleProvider;
    private final jm0.j<f> oneTrustSdkFactoryProvider;
    private final jm0.j<i> oneTrustSyncFeatureToggleProvider;
    private final jm0.j<l> oneTrustTokenApiProvider;
    private final jm0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;

    private b(jm0.j<Context> jVar, jm0.j<com.disney.wdpro.commons.n> jVar2, jm0.j<LiveConfigurations> jVar3, jm0.j<a90.b> jVar4, jm0.j<z80.b> jVar5, jm0.j<com.disney.wdpro.analytics.k> jVar6, jm0.j<l> jVar7, jm0.j<i> jVar8, jm0.j<AuthenticationManager> jVar9, jm0.j<f> jVar10, jm0.j<l0> jVar11, jm0.j<com.disney.wdpro.commons.i18n.a> jVar12, jm0.j<IdentityClient> jVar13) {
        this.contextProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
        this.liveConfigurationsProvider = jVar3;
        this.oneTrustFeatureToggleProvider = jVar4;
        this.mapFeatureToggleProvider = jVar5;
        this.analyticsHelperProvider = jVar6;
        this.oneTrustTokenApiProvider = jVar7;
        this.oneTrustSyncFeatureToggleProvider = jVar8;
        this.authenticationManagerProvider = jVar9;
        this.oneTrustSdkFactoryProvider = jVar10;
        this.ioDispatcherProvider = jVar11;
        this.disneyLocaleProvider = jVar12;
        this.identityClientProvider = jVar13;
    }

    public static b a(jm0.j<Context> jVar, jm0.j<com.disney.wdpro.commons.n> jVar2, jm0.j<LiveConfigurations> jVar3, jm0.j<a90.b> jVar4, jm0.j<z80.b> jVar5, jm0.j<com.disney.wdpro.analytics.k> jVar6, jm0.j<l> jVar7, jm0.j<i> jVar8, jm0.j<AuthenticationManager> jVar9, jm0.j<f> jVar10, jm0.j<l0> jVar11, jm0.j<com.disney.wdpro.commons.i18n.a> jVar12, jm0.j<IdentityClient> jVar13) {
        return new b(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static a c(Context context, com.disney.wdpro.commons.n nVar, LiveConfigurations liveConfigurations, a90.b bVar, z80.b bVar2, com.disney.wdpro.analytics.k kVar, l lVar, i iVar, AuthenticationManager authenticationManager, f fVar, l0 l0Var, com.disney.wdpro.commons.i18n.a aVar, IdentityClient identityClient) {
        return new a(context, nVar, liveConfigurations, bVar, bVar2, kVar, lVar, iVar, authenticationManager, fVar, l0Var, aVar, identityClient);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (a90.b) this.oneTrustFeatureToggleProvider.get(), (z80.b) this.mapFeatureToggleProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (l) this.oneTrustTokenApiProvider.get(), (i) this.oneTrustSyncFeatureToggleProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (f) this.oneTrustSdkFactoryProvider.get(), (l0) this.ioDispatcherProvider.get(), (com.disney.wdpro.commons.i18n.a) this.disneyLocaleProvider.get(), (IdentityClient) this.identityClientProvider.get());
    }
}
