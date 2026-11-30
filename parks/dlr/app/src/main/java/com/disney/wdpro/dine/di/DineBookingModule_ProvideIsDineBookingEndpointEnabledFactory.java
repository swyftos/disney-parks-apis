package com.disney.wdpro.dine.di;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineBookingModule_ProvideIsDineBookingEndpointEnabledFactory implements e<Boolean> {
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final DineBookingModule module;
    private final j<RemoteConfiguration> remoteConfigurationProvider;

    private DineBookingModule_ProvideIsDineBookingEndpointEnabledFactory(DineBookingModule dineBookingModule, j<RemoteConfiguration> jVar, j<com.disney.wdpro.commons.utils.a> jVar2) {
        this.module = dineBookingModule;
        this.remoteConfigurationProvider = jVar;
        this.appVersionUtilsProvider = jVar2;
    }

    public static DineBookingModule_ProvideIsDineBookingEndpointEnabledFactory create(DineBookingModule dineBookingModule, j<RemoteConfiguration> jVar, j<com.disney.wdpro.commons.utils.a> jVar2) {
        return new DineBookingModule_ProvideIsDineBookingEndpointEnabledFactory(dineBookingModule, jVar, jVar2);
    }

    public static Boolean provideIsDineBookingEndpointEnabled(DineBookingModule dineBookingModule, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar) {
        return (Boolean) i.e(dineBookingModule.provideIsDineBookingEndpointEnabled(remoteConfiguration, aVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Boolean m81get() {
        return provideIsDineBookingEndpointEnabled(this.module, (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
    }
}
