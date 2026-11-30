package com.disney.wdpro.facilityui.fragments.detail.config;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.MultiLocationDelegateAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDetailModule_ProvideMultiLocationDelegateAdapterFactory implements Factory {
    private final FacilityDetailModule module;
    private final Provider<MultiLocationDelegateAdapter> multiLocationDelegateAdapterProvider;

    public FacilityDetailModule_ProvideMultiLocationDelegateAdapterFactory(FacilityDetailModule facilityDetailModule, Provider<MultiLocationDelegateAdapter> provider) {
        this.module = facilityDetailModule;
        this.multiLocationDelegateAdapterProvider = provider;
    }

    public static FacilityDetailModule_ProvideMultiLocationDelegateAdapterFactory create(FacilityDetailModule facilityDetailModule, Provider<MultiLocationDelegateAdapter> provider) {
        return new FacilityDetailModule_ProvideMultiLocationDelegateAdapterFactory(facilityDetailModule, provider);
    }

    public static DelegateAdapter provideInstance(FacilityDetailModule facilityDetailModule, Provider<MultiLocationDelegateAdapter> provider) {
        return proxyProvideMultiLocationDelegateAdapter(facilityDetailModule, provider.get());
    }

    public static DelegateAdapter proxyProvideMultiLocationDelegateAdapter(FacilityDetailModule facilityDetailModule, MultiLocationDelegateAdapter multiLocationDelegateAdapter) {
        return (DelegateAdapter) Preconditions.checkNotNull(facilityDetailModule.provideMultiLocationDelegateAdapter(multiLocationDelegateAdapter), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public DelegateAdapter get() {
        return provideInstance(this.module, this.multiLocationDelegateAdapterProvider);
    }
}
