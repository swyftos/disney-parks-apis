package com.disney.wdpro.facilityui.fragments.detail;

import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.facilityui.fragments.detail.cta.CallToBookCTAProviderImpl;
import com.disney.wdpro.support.acp.ACPUtils;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityTitleDelegateAdapter_Factory implements Factory {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<CallToBookCTAProviderImpl> callToBookCTAProvider;

    public FacilityTitleDelegateAdapter_Factory(Provider<CallToBookCTAProviderImpl> provider, Provider<ACPUtils> provider2, Provider<AnalyticsHelper> provider3) {
        this.callToBookCTAProvider = provider;
        this.acpUtilsProvider = provider2;
        this.analyticsHelperProvider = provider3;
    }

    public static FacilityTitleDelegateAdapter_Factory create(Provider<CallToBookCTAProviderImpl> provider, Provider<ACPUtils> provider2, Provider<AnalyticsHelper> provider3) {
        return new FacilityTitleDelegateAdapter_Factory(provider, provider2, provider3);
    }

    public static FacilityTitleDelegateAdapter newFacilityTitleDelegateAdapter(CallToBookCTAProviderImpl callToBookCTAProviderImpl, ACPUtils aCPUtils, AnalyticsHelper analyticsHelper) {
        return new FacilityTitleDelegateAdapter(callToBookCTAProviderImpl, aCPUtils, analyticsHelper);
    }

    public static FacilityTitleDelegateAdapter provideInstance(Provider<CallToBookCTAProviderImpl> provider, Provider<ACPUtils> provider2, Provider<AnalyticsHelper> provider3) {
        return new FacilityTitleDelegateAdapter(provider.get(), provider2.get(), provider3.get());
    }

    @Override // javax.inject.Provider
    public FacilityTitleDelegateAdapter get() {
        return provideInstance(this.callToBookCTAProvider, this.acpUtilsProvider, this.analyticsHelperProvider);
    }
}
