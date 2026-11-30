package com.disney.wdpro.park.onetrust;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.profile_ui.identity.IdentityClient;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class b implements tk0.e<a> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.commons.i18n.a> disneyLocaleProvider;
    private final tk0.j<IdentityClient> identityClientProvider;
    private final tk0.j<l0> ioDispatcherProvider;
    private final tk0.j<LiveConfigurations> liveConfigurationsProvider;
    private final tk0.j<z70.b> mapFeatureToggleProvider;
    private final tk0.j<a80.b> oneTrustFeatureToggleProvider;
    private final tk0.j<f> oneTrustSdkFactoryProvider;
    private final tk0.j<i> oneTrustSyncFeatureToggleProvider;
    private final tk0.j<l> oneTrustTokenApiProvider;
    private final tk0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;

    private b(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.commons.n> jVar2, tk0.j<LiveConfigurations> jVar3, tk0.j<a80.b> jVar4, tk0.j<z70.b> jVar5, tk0.j<com.disney.wdpro.analytics.k> jVar6, tk0.j<l> jVar7, tk0.j<i> jVar8, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar9, tk0.j<f> jVar10, tk0.j<l0> jVar11, tk0.j<com.disney.wdpro.commons.i18n.a> jVar12, tk0.j<IdentityClient> jVar13) {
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

    public static b a(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.commons.n> jVar2, tk0.j<LiveConfigurations> jVar3, tk0.j<a80.b> jVar4, tk0.j<z70.b> jVar5, tk0.j<com.disney.wdpro.analytics.k> jVar6, tk0.j<l> jVar7, tk0.j<i> jVar8, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar9, tk0.j<f> jVar10, tk0.j<l0> jVar11, tk0.j<com.disney.wdpro.commons.i18n.a> jVar12, tk0.j<IdentityClient> jVar13) {
        return new b(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static a c(Context context, com.disney.wdpro.commons.n nVar, LiveConfigurations liveConfigurations, a80.b bVar, z70.b bVar2, com.disney.wdpro.analytics.k kVar, l lVar, i iVar, com.disney.wdpro.httpclient.authentication.f fVar, f fVar2, l0 l0Var, com.disney.wdpro.commons.i18n.a aVar, IdentityClient identityClient) {
        return new a(context, nVar, liveConfigurations, bVar, bVar2, kVar, lVar, iVar, fVar, fVar2, l0Var, aVar, identityClient);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (a80.b) this.oneTrustFeatureToggleProvider.get(), (z70.b) this.mapFeatureToggleProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (l) this.oneTrustTokenApiProvider.get(), (i) this.oneTrustSyncFeatureToggleProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (f) this.oneTrustSdkFactoryProvider.get(), (l0) this.ioDispatcherProvider.get(), (com.disney.wdpro.commons.i18n.a) this.disneyLocaleProvider.get(), (IdentityClient) this.identityClientProvider.get());
    }
}
