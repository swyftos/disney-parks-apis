package com.disney.wdpro.facilityui.fragments.detail.config;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.FacilityShowTimesDelegateAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDetailModule_ProvideShowTimesAdapterFactory implements Factory {
    private final Provider<FacilityShowTimesDelegateAdapter> facilityShowTimesDelegateAdapterProvider;
    private final FacilityDetailModule module;

    public FacilityDetailModule_ProvideShowTimesAdapterFactory(FacilityDetailModule facilityDetailModule, Provider<FacilityShowTimesDelegateAdapter> provider) {
        this.module = facilityDetailModule;
        this.facilityShowTimesDelegateAdapterProvider = provider;
    }

    public static FacilityDetailModule_ProvideShowTimesAdapterFactory create(FacilityDetailModule facilityDetailModule, Provider<FacilityShowTimesDelegateAdapter> provider) {
        return new FacilityDetailModule_ProvideShowTimesAdapterFactory(facilityDetailModule, provider);
    }

    public static DelegateAdapter provideInstance(FacilityDetailModule facilityDetailModule, Provider<FacilityShowTimesDelegateAdapter> provider) {
        return proxyProvideShowTimesAdapter(facilityDetailModule, provider.get());
    }

    public static DelegateAdapter proxyProvideShowTimesAdapter(FacilityDetailModule facilityDetailModule, FacilityShowTimesDelegateAdapter facilityShowTimesDelegateAdapter) {
        return (DelegateAdapter) Preconditions.checkNotNull(facilityDetailModule.provideShowTimesAdapter(facilityShowTimesDelegateAdapter), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public DelegateAdapter get() {
        return provideInstance(this.module, this.facilityShowTimesDelegateAdapterProvider);
    }
}
