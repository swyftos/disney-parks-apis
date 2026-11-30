package com.disney.wdpro.facilityui.fragments.detail;

import android.content.Context;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.facilityui.FacilityNavigationEntriesProvider;
import com.disney.wdpro.facilityui.manager.FacilityTypeContainer;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.dataservice.ACPEnvironment;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class PromotionDelegateAdapter_Factory implements Factory {
    private final Provider<ACPEnvironment> acpEnvironmentProvider;
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<Context> contextProvider;
    private final Provider<PromotionDelegateAdapter.PromotionNavigationEntry> entryProvider;
    private final Provider<FacilityEnvironment> environmentProvider;
    private final Provider<FacilityDAO> facilityDAOProvider;
    private final Provider<FacilityNavigationEntriesProvider> facilityNavigationEntriesProvider;
    private final Provider<FacilityTypeContainer> facilityTypeContainerProvider;

    public PromotionDelegateAdapter_Factory(Provider<Context> provider, Provider<FacilityDAO> provider2, Provider<FacilityTypeContainer> provider3, Provider<PromotionDelegateAdapter.PromotionNavigationEntry> provider4, Provider<FacilityEnvironment> provider5, Provider<ACPUtils> provider6, Provider<AnalyticsHelper> provider7, Provider<ACPEnvironment> provider8, Provider<FacilityNavigationEntriesProvider> provider9) {
        this.contextProvider = provider;
        this.facilityDAOProvider = provider2;
        this.facilityTypeContainerProvider = provider3;
        this.entryProvider = provider4;
        this.environmentProvider = provider5;
        this.acpUtilsProvider = provider6;
        this.analyticsHelperProvider = provider7;
        this.acpEnvironmentProvider = provider8;
        this.facilityNavigationEntriesProvider = provider9;
    }

    public static PromotionDelegateAdapter_Factory create(Provider<Context> provider, Provider<FacilityDAO> provider2, Provider<FacilityTypeContainer> provider3, Provider<PromotionDelegateAdapter.PromotionNavigationEntry> provider4, Provider<FacilityEnvironment> provider5, Provider<ACPUtils> provider6, Provider<AnalyticsHelper> provider7, Provider<ACPEnvironment> provider8, Provider<FacilityNavigationEntriesProvider> provider9) {
        return new PromotionDelegateAdapter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static PromotionDelegateAdapter newPromotionDelegateAdapter(Context context, FacilityDAO facilityDAO, FacilityTypeContainer facilityTypeContainer, PromotionDelegateAdapter.PromotionNavigationEntry promotionNavigationEntry, FacilityEnvironment facilityEnvironment, ACPUtils aCPUtils, AnalyticsHelper analyticsHelper, ACPEnvironment aCPEnvironment, FacilityNavigationEntriesProvider facilityNavigationEntriesProvider) {
        return new PromotionDelegateAdapter(context, facilityDAO, facilityTypeContainer, promotionNavigationEntry, facilityEnvironment, aCPUtils, analyticsHelper, aCPEnvironment, facilityNavigationEntriesProvider);
    }

    public static PromotionDelegateAdapter provideInstance(Provider<Context> provider, Provider<FacilityDAO> provider2, Provider<FacilityTypeContainer> provider3, Provider<PromotionDelegateAdapter.PromotionNavigationEntry> provider4, Provider<FacilityEnvironment> provider5, Provider<ACPUtils> provider6, Provider<AnalyticsHelper> provider7, Provider<ACPEnvironment> provider8, Provider<FacilityNavigationEntriesProvider> provider9) {
        return new PromotionDelegateAdapter(provider.get(), provider2.get(), provider3.get(), provider4.get(), provider5.get(), provider6.get(), provider7.get(), provider8.get(), provider9.get());
    }

    @Override // javax.inject.Provider
    public PromotionDelegateAdapter get() {
        return provideInstance(this.contextProvider, this.facilityDAOProvider, this.facilityTypeContainerProvider, this.entryProvider, this.environmentProvider, this.acpUtilsProvider, this.analyticsHelperProvider, this.acpEnvironmentProvider, this.facilityNavigationEntriesProvider);
    }
}
