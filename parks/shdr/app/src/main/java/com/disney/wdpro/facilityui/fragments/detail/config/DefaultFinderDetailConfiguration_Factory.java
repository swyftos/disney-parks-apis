package com.disney.wdpro.facilityui.fragments.detail.config;

import com.disney.wdpro.facilityui.model.FacilityDetailScreenConfigsWrapper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class DefaultFinderDetailConfiguration_Factory implements Factory {
    private final Provider<FacilityDetailScreenConfigsWrapper> facilityDetailScreenConfigsWrapperProvider;

    public DefaultFinderDetailConfiguration_Factory(Provider<FacilityDetailScreenConfigsWrapper> provider) {
        this.facilityDetailScreenConfigsWrapperProvider = provider;
    }

    public static DefaultFinderDetailConfiguration_Factory create(Provider<FacilityDetailScreenConfigsWrapper> provider) {
        return new DefaultFinderDetailConfiguration_Factory(provider);
    }

    public static DefaultFinderDetailConfiguration newDefaultFinderDetailConfiguration(FacilityDetailScreenConfigsWrapper facilityDetailScreenConfigsWrapper) {
        return new DefaultFinderDetailConfiguration(facilityDetailScreenConfigsWrapper);
    }

    public static DefaultFinderDetailConfiguration provideInstance(Provider<FacilityDetailScreenConfigsWrapper> provider) {
        return new DefaultFinderDetailConfiguration(provider.get());
    }

    @Override // javax.inject.Provider
    public DefaultFinderDetailConfiguration get() {
        return provideInstance(this.facilityDetailScreenConfigsWrapperProvider);
    }
}
