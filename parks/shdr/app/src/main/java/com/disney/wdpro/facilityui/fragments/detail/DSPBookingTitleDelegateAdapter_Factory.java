package com.disney.wdpro.facilityui.fragments.detail;

import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.facilityui.fragments.detail.cta.CallToBookCTAProviderImpl;
import com.disney.wdpro.support.acp.ACPUtils;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class DSPBookingTitleDelegateAdapter_Factory implements Factory {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<CallToBookCTAProviderImpl> callToBookCTAProvider;
    private final Provider<FacilityDAO> facilityDAOProvider;

    public DSPBookingTitleDelegateAdapter_Factory(Provider<CallToBookCTAProviderImpl> provider, Provider<ACPUtils> provider2, Provider<AnalyticsHelper> provider3, Provider<FacilityDAO> provider4) {
        this.callToBookCTAProvider = provider;
        this.acpUtilsProvider = provider2;
        this.analyticsHelperProvider = provider3;
        this.facilityDAOProvider = provider4;
    }

    public static DSPBookingTitleDelegateAdapter_Factory create(Provider<CallToBookCTAProviderImpl> provider, Provider<ACPUtils> provider2, Provider<AnalyticsHelper> provider3, Provider<FacilityDAO> provider4) {
        return new DSPBookingTitleDelegateAdapter_Factory(provider, provider2, provider3, provider4);
    }

    public static DSPBookingTitleDelegateAdapter newDSPBookingTitleDelegateAdapter(CallToBookCTAProviderImpl callToBookCTAProviderImpl, ACPUtils aCPUtils, AnalyticsHelper analyticsHelper, FacilityDAO facilityDAO) {
        return new DSPBookingTitleDelegateAdapter(callToBookCTAProviderImpl, aCPUtils, analyticsHelper, facilityDAO);
    }

    public static DSPBookingTitleDelegateAdapter provideInstance(Provider<CallToBookCTAProviderImpl> provider, Provider<ACPUtils> provider2, Provider<AnalyticsHelper> provider3, Provider<FacilityDAO> provider4) {
        return new DSPBookingTitleDelegateAdapter(provider.get(), provider2.get(), provider3.get(), provider4.get());
    }

    @Override // javax.inject.Provider
    public DSPBookingTitleDelegateAdapter get() {
        return provideInstance(this.callToBookCTAProvider, this.acpUtilsProvider, this.analyticsHelperProvider, this.facilityDAOProvider);
    }
}
