package com.disney.wdpro.dine.di;

import android.content.Context;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.deeplink.a0;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineBookingModule_ProvideDeepLinkNavigationProviderFactory implements e<a0> {
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<Context> contextProvider;
    private final DineBookingModule module;
    private final j<RemoteConfiguration> remoteConfigurationProvider;

    private DineBookingModule_ProvideDeepLinkNavigationProviderFactory(DineBookingModule dineBookingModule, j<Context> jVar, j<RemoteConfiguration> jVar2, j<com.disney.wdpro.commons.utils.a> jVar3) {
        this.module = dineBookingModule;
        this.contextProvider = jVar;
        this.remoteConfigurationProvider = jVar2;
        this.appVersionUtilsProvider = jVar3;
    }

    public static DineBookingModule_ProvideDeepLinkNavigationProviderFactory create(DineBookingModule dineBookingModule, j<Context> jVar, j<RemoteConfiguration> jVar2, j<com.disney.wdpro.commons.utils.a> jVar3) {
        return new DineBookingModule_ProvideDeepLinkNavigationProviderFactory(dineBookingModule, jVar, jVar2, jVar3);
    }

    public static a0 provideDeepLinkNavigationProvider(DineBookingModule dineBookingModule, Context context, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar) {
        return (a0) i.e(dineBookingModule.provideDeepLinkNavigationProvider(context, remoteConfiguration, aVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public a0 m75get() {
        return provideDeepLinkNavigationProvider(this.module, (Context) this.contextProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
    }
}
