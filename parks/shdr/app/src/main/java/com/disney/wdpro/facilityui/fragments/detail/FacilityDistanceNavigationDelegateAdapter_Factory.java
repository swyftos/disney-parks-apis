package com.disney.wdpro.facilityui.fragments.detail;

import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.facilityui.fragments.detail.cta.FindOnMapProviderImpl;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.viewmodels.FinderShareViewModel;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDistanceNavigationDelegateAdapter_Factory implements Factory {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<FacilityUIManager> facilityUIManagerProvider;
    private final Provider<FindOnMapProviderImpl> findOnMapProviderImplProvider;
    private final Provider<FinderShareViewModel> finderShareViewModelProvider;

    public FacilityDistanceNavigationDelegateAdapter_Factory(Provider<FindOnMapProviderImpl> provider, Provider<AnalyticsHelper> provider2, Provider<FacilityUIManager> provider3, Provider<FinderShareViewModel> provider4) {
        this.findOnMapProviderImplProvider = provider;
        this.analyticsHelperProvider = provider2;
        this.facilityUIManagerProvider = provider3;
        this.finderShareViewModelProvider = provider4;
    }

    public static FacilityDistanceNavigationDelegateAdapter_Factory create(Provider<FindOnMapProviderImpl> provider, Provider<AnalyticsHelper> provider2, Provider<FacilityUIManager> provider3, Provider<FinderShareViewModel> provider4) {
        return new FacilityDistanceNavigationDelegateAdapter_Factory(provider, provider2, provider3, provider4);
    }

    public static FacilityDistanceNavigationDelegateAdapter newFacilityDistanceNavigationDelegateAdapter(FindOnMapProviderImpl findOnMapProviderImpl, AnalyticsHelper analyticsHelper, FacilityUIManager facilityUIManager, FinderShareViewModel finderShareViewModel) {
        return new FacilityDistanceNavigationDelegateAdapter(findOnMapProviderImpl, analyticsHelper, facilityUIManager, finderShareViewModel);
    }

    public static FacilityDistanceNavigationDelegateAdapter provideInstance(Provider<FindOnMapProviderImpl> provider, Provider<AnalyticsHelper> provider2, Provider<FacilityUIManager> provider3, Provider<FinderShareViewModel> provider4) {
        return new FacilityDistanceNavigationDelegateAdapter(provider.get(), provider2.get(), provider3.get(), provider4.get());
    }

    @Override // javax.inject.Provider
    public FacilityDistanceNavigationDelegateAdapter get() {
        return provideInstance(this.findOnMapProviderImplProvider, this.analyticsHelperProvider, this.facilityUIManagerProvider, this.finderShareViewModelProvider);
    }
}
