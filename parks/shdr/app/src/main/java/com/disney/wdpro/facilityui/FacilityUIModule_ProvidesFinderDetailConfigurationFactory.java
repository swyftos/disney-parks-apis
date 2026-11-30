package com.disney.wdpro.facilityui;

import com.disney.wdpro.facilityui.fragments.detail.config.DefaultFinderDetailConfiguration;
import com.disney.wdpro.facilityui.fragments.detail.config.FinderDetailConfiguration;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityUIModule_ProvidesFinderDetailConfigurationFactory implements Factory {
    private final Provider<DefaultFinderDetailConfiguration> defaultFinderDetailConfigurationProvider;
    private final FacilityUIModule module;

    public FacilityUIModule_ProvidesFinderDetailConfigurationFactory(FacilityUIModule facilityUIModule, Provider<DefaultFinderDetailConfiguration> provider) {
        this.module = facilityUIModule;
        this.defaultFinderDetailConfigurationProvider = provider;
    }

    public static FacilityUIModule_ProvidesFinderDetailConfigurationFactory create(FacilityUIModule facilityUIModule, Provider<DefaultFinderDetailConfiguration> provider) {
        return new FacilityUIModule_ProvidesFinderDetailConfigurationFactory(facilityUIModule, provider);
    }

    public static FinderDetailConfiguration provideInstance(FacilityUIModule facilityUIModule, Provider<DefaultFinderDetailConfiguration> provider) {
        return proxyProvidesFinderDetailConfiguration(facilityUIModule, provider.get());
    }

    public static FinderDetailConfiguration proxyProvidesFinderDetailConfiguration(FacilityUIModule facilityUIModule, DefaultFinderDetailConfiguration defaultFinderDetailConfiguration) {
        return (FinderDetailConfiguration) Preconditions.checkNotNull(facilityUIModule.providesFinderDetailConfiguration(defaultFinderDetailConfiguration), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public FinderDetailConfiguration get() {
        return provideInstance(this.module, this.defaultFinderDetailConfigurationProvider);
    }
}
