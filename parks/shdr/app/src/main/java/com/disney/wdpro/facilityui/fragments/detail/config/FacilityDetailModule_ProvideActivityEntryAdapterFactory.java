package com.disney.wdpro.facilityui.fragments.detail.config;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.ActivityEntryAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDetailModule_ProvideActivityEntryAdapterFactory implements Factory {
    private final Provider<ActivityEntryAdapter> activityEntryAdapterProvider;
    private final FacilityDetailModule module;

    public FacilityDetailModule_ProvideActivityEntryAdapterFactory(FacilityDetailModule facilityDetailModule, Provider<ActivityEntryAdapter> provider) {
        this.module = facilityDetailModule;
        this.activityEntryAdapterProvider = provider;
    }

    public static FacilityDetailModule_ProvideActivityEntryAdapterFactory create(FacilityDetailModule facilityDetailModule, Provider<ActivityEntryAdapter> provider) {
        return new FacilityDetailModule_ProvideActivityEntryAdapterFactory(facilityDetailModule, provider);
    }

    public static DelegateAdapter provideInstance(FacilityDetailModule facilityDetailModule, Provider<ActivityEntryAdapter> provider) {
        return proxyProvideActivityEntryAdapter(facilityDetailModule, provider.get());
    }

    public static DelegateAdapter proxyProvideActivityEntryAdapter(FacilityDetailModule facilityDetailModule, ActivityEntryAdapter activityEntryAdapter) {
        return (DelegateAdapter) Preconditions.checkNotNull(facilityDetailModule.provideActivityEntryAdapter(activityEntryAdapter), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public DelegateAdapter get() {
        return provideInstance(this.module, this.activityEntryAdapterProvider);
    }
}
