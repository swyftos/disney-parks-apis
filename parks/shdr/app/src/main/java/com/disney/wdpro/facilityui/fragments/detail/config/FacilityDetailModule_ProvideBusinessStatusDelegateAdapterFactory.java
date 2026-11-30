package com.disney.wdpro.facilityui.fragments.detail.config;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.BusinessStatusDelegateAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDetailModule_ProvideBusinessStatusDelegateAdapterFactory implements Factory {
    private final Provider<BusinessStatusDelegateAdapter> businessStatusDelegateAdapterProvider;
    private final FacilityDetailModule module;

    public FacilityDetailModule_ProvideBusinessStatusDelegateAdapterFactory(FacilityDetailModule facilityDetailModule, Provider<BusinessStatusDelegateAdapter> provider) {
        this.module = facilityDetailModule;
        this.businessStatusDelegateAdapterProvider = provider;
    }

    public static FacilityDetailModule_ProvideBusinessStatusDelegateAdapterFactory create(FacilityDetailModule facilityDetailModule, Provider<BusinessStatusDelegateAdapter> provider) {
        return new FacilityDetailModule_ProvideBusinessStatusDelegateAdapterFactory(facilityDetailModule, provider);
    }

    public static DelegateAdapter provideInstance(FacilityDetailModule facilityDetailModule, Provider<BusinessStatusDelegateAdapter> provider) {
        return proxyProvideBusinessStatusDelegateAdapter(facilityDetailModule, provider.get());
    }

    public static DelegateAdapter proxyProvideBusinessStatusDelegateAdapter(FacilityDetailModule facilityDetailModule, BusinessStatusDelegateAdapter businessStatusDelegateAdapter) {
        return (DelegateAdapter) Preconditions.checkNotNull(facilityDetailModule.provideBusinessStatusDelegateAdapter(businessStatusDelegateAdapter), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public DelegateAdapter get() {
        return provideInstance(this.module, this.businessStatusDelegateAdapterProvider);
    }
}
