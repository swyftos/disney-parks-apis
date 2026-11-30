package com.disney.wdpro.dine.di;

import android.content.Context;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.deeplink.c0;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class DineBookingModule_ProvideDeepLinkNavigationProviderFactory implements e<c0> {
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

    public static c0 provideDeepLinkNavigationProvider(DineBookingModule dineBookingModule, Context context, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar) {
        return (c0) i.e(dineBookingModule.provideDeepLinkNavigationProvider(context, remoteConfiguration, aVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c0 m111get() {
        return provideDeepLinkNavigationProvider(this.module, (Context) this.contextProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
    }
}
