package com.disney.wdpro.facilityui.fragments.detail.config;

import android.content.Context;
import com.disney.wdpro.facilityui.fragments.detail.FacilityFacetDelegateAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDetailModule_ProvidesEntertainmentFacetAdapterFactory implements Factory {
    private final Provider<Context> contextProvider;
    private final FacilityDetailModule module;

    public FacilityDetailModule_ProvidesEntertainmentFacetAdapterFactory(FacilityDetailModule facilityDetailModule, Provider<Context> provider) {
        this.module = facilityDetailModule;
        this.contextProvider = provider;
    }

    public static FacilityDetailModule_ProvidesEntertainmentFacetAdapterFactory create(FacilityDetailModule facilityDetailModule, Provider<Context> provider) {
        return new FacilityDetailModule_ProvidesEntertainmentFacetAdapterFactory(facilityDetailModule, provider);
    }

    public static FacilityFacetDelegateAdapter provideInstance(FacilityDetailModule facilityDetailModule, Provider<Context> provider) {
        return proxyProvidesEntertainmentFacetAdapter(facilityDetailModule, provider.get());
    }

    public static FacilityFacetDelegateAdapter proxyProvidesEntertainmentFacetAdapter(FacilityDetailModule facilityDetailModule, Context context) {
        return (FacilityFacetDelegateAdapter) Preconditions.checkNotNull(facilityDetailModule.providesEntertainmentFacetAdapter(context), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public FacilityFacetDelegateAdapter get() {
        return provideInstance(this.module, this.contextProvider);
    }
}
