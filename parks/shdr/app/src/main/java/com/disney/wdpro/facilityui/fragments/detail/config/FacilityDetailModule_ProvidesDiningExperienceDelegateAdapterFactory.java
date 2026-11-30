package com.disney.wdpro.facilityui.fragments.detail.config;

import android.content.Context;
import com.disney.wdpro.facilityui.fragments.detail.FacilityFacetGroupDelegateAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDetailModule_ProvidesDiningExperienceDelegateAdapterFactory implements Factory {
    private final Provider<Context> contextProvider;
    private final FacilityDetailModule module;

    public FacilityDetailModule_ProvidesDiningExperienceDelegateAdapterFactory(FacilityDetailModule facilityDetailModule, Provider<Context> provider) {
        this.module = facilityDetailModule;
        this.contextProvider = provider;
    }

    public static FacilityDetailModule_ProvidesDiningExperienceDelegateAdapterFactory create(FacilityDetailModule facilityDetailModule, Provider<Context> provider) {
        return new FacilityDetailModule_ProvidesDiningExperienceDelegateAdapterFactory(facilityDetailModule, provider);
    }

    public static FacilityFacetGroupDelegateAdapter provideInstance(FacilityDetailModule facilityDetailModule, Provider<Context> provider) {
        return proxyProvidesDiningExperienceDelegateAdapter(facilityDetailModule, provider.get());
    }

    public static FacilityFacetGroupDelegateAdapter proxyProvidesDiningExperienceDelegateAdapter(FacilityDetailModule facilityDetailModule, Context context) {
        return (FacilityFacetGroupDelegateAdapter) Preconditions.checkNotNull(facilityDetailModule.providesDiningExperienceDelegateAdapter(context), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public FacilityFacetGroupDelegateAdapter get() {
        return provideInstance(this.module, this.contextProvider);
    }
}
