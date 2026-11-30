package com.disney.wdpro.dine.di;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.service.business.dining.FeatureToggleWrapper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineBookingModule_ProvideFeatureToggleWrapperFactory implements e<FeatureToggleWrapper> {
    private final j<Boolean> isDineBookingEndpointEnabledProvider;
    private final DineBookingModule module;
    private final j<RemoteConfiguration> remoteConfigurationProvider;

    private DineBookingModule_ProvideFeatureToggleWrapperFactory(DineBookingModule dineBookingModule, j<RemoteConfiguration> jVar, j<Boolean> jVar2) {
        this.module = dineBookingModule;
        this.remoteConfigurationProvider = jVar;
        this.isDineBookingEndpointEnabledProvider = jVar2;
    }

    public static DineBookingModule_ProvideFeatureToggleWrapperFactory create(DineBookingModule dineBookingModule, j<RemoteConfiguration> jVar, j<Boolean> jVar2) {
        return new DineBookingModule_ProvideFeatureToggleWrapperFactory(dineBookingModule, jVar, jVar2);
    }

    public static FeatureToggleWrapper provideFeatureToggleWrapper(DineBookingModule dineBookingModule, RemoteConfiguration remoteConfiguration, boolean z) {
        return (FeatureToggleWrapper) i.e(dineBookingModule.provideFeatureToggleWrapper(remoteConfiguration, z));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FeatureToggleWrapper m79get() {
        return provideFeatureToggleWrapper(this.module, (RemoteConfiguration) this.remoteConfigurationProvider.get(), ((Boolean) this.isDineBookingEndpointEnabledProvider.get()).booleanValue());
    }
}
