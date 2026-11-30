package com.disney.wdpro.facilityui.fragments.detail.config;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.EntertainmentDurationDelegateAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDetailModule_ProvideEntertaimentDurationAdapterFactory implements Factory {
    private final Provider<EntertainmentDurationDelegateAdapter> entertainmentDurationDelegateAdapterProvider;
    private final FacilityDetailModule module;

    public FacilityDetailModule_ProvideEntertaimentDurationAdapterFactory(FacilityDetailModule facilityDetailModule, Provider<EntertainmentDurationDelegateAdapter> provider) {
        this.module = facilityDetailModule;
        this.entertainmentDurationDelegateAdapterProvider = provider;
    }

    public static FacilityDetailModule_ProvideEntertaimentDurationAdapterFactory create(FacilityDetailModule facilityDetailModule, Provider<EntertainmentDurationDelegateAdapter> provider) {
        return new FacilityDetailModule_ProvideEntertaimentDurationAdapterFactory(facilityDetailModule, provider);
    }

    public static DelegateAdapter provideInstance(FacilityDetailModule facilityDetailModule, Provider<EntertainmentDurationDelegateAdapter> provider) {
        return proxyProvideEntertaimentDurationAdapter(facilityDetailModule, provider.get());
    }

    public static DelegateAdapter proxyProvideEntertaimentDurationAdapter(FacilityDetailModule facilityDetailModule, EntertainmentDurationDelegateAdapter entertainmentDurationDelegateAdapter) {
        return (DelegateAdapter) Preconditions.checkNotNull(facilityDetailModule.provideEntertaimentDurationAdapter(entertainmentDurationDelegateAdapter), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public DelegateAdapter get() {
        return provideInstance(this.module, this.entertainmentDurationDelegateAdapterProvider);
    }
}
