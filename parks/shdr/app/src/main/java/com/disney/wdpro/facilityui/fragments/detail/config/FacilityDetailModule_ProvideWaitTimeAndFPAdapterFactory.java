package com.disney.wdpro.facilityui.fragments.detail.config;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.FacilityWaitTimesAndFastPassReturnTimesDelegateAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDetailModule_ProvideWaitTimeAndFPAdapterFactory implements Factory {
    private final Provider<FacilityWaitTimesAndFastPassReturnTimesDelegateAdapter> facilityWaitTimeAndFPDelegateAdapterProvider;
    private final FacilityDetailModule module;

    public FacilityDetailModule_ProvideWaitTimeAndFPAdapterFactory(FacilityDetailModule facilityDetailModule, Provider<FacilityWaitTimesAndFastPassReturnTimesDelegateAdapter> provider) {
        this.module = facilityDetailModule;
        this.facilityWaitTimeAndFPDelegateAdapterProvider = provider;
    }

    public static FacilityDetailModule_ProvideWaitTimeAndFPAdapterFactory create(FacilityDetailModule facilityDetailModule, Provider<FacilityWaitTimesAndFastPassReturnTimesDelegateAdapter> provider) {
        return new FacilityDetailModule_ProvideWaitTimeAndFPAdapterFactory(facilityDetailModule, provider);
    }

    public static DelegateAdapter provideInstance(FacilityDetailModule facilityDetailModule, Provider<FacilityWaitTimesAndFastPassReturnTimesDelegateAdapter> provider) {
        return proxyProvideWaitTimeAndFPAdapter(facilityDetailModule, provider.get());
    }

    public static DelegateAdapter proxyProvideWaitTimeAndFPAdapter(FacilityDetailModule facilityDetailModule, FacilityWaitTimesAndFastPassReturnTimesDelegateAdapter facilityWaitTimesAndFastPassReturnTimesDelegateAdapter) {
        return (DelegateAdapter) Preconditions.checkNotNull(facilityDetailModule.provideWaitTimeAndFPAdapter(facilityWaitTimesAndFastPassReturnTimesDelegateAdapter), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public DelegateAdapter get() {
        return provideInstance(this.module, this.facilityWaitTimeAndFPDelegateAdapterProvider);
    }
}
