package com.disney.wdpro.facilityui.fragments.detail;

import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.facilityui.fragments.detail.cta.FindOnMapProviderImpl;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MultiLocationDelegateAdapter_Factory implements Factory {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<FindOnMapProviderImpl> findOnMapProviderImplProvider;

    public MultiLocationDelegateAdapter_Factory(Provider<FindOnMapProviderImpl> provider, Provider<AnalyticsHelper> provider2) {
        this.findOnMapProviderImplProvider = provider;
        this.analyticsHelperProvider = provider2;
    }

    public static MultiLocationDelegateAdapter_Factory create(Provider<FindOnMapProviderImpl> provider, Provider<AnalyticsHelper> provider2) {
        return new MultiLocationDelegateAdapter_Factory(provider, provider2);
    }

    public static MultiLocationDelegateAdapter newMultiLocationDelegateAdapter(FindOnMapProviderImpl findOnMapProviderImpl, AnalyticsHelper analyticsHelper) {
        return new MultiLocationDelegateAdapter(findOnMapProviderImpl, analyticsHelper);
    }

    public static MultiLocationDelegateAdapter provideInstance(Provider<FindOnMapProviderImpl> provider, Provider<AnalyticsHelper> provider2) {
        return new MultiLocationDelegateAdapter(provider.get(), provider2.get());
    }

    @Override // javax.inject.Provider
    public MultiLocationDelegateAdapter get() {
        return provideInstance(this.findOnMapProviderImplProvider, this.analyticsHelperProvider);
    }
}
