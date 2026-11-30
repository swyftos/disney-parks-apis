package com.disney.wdpro.facilityui.fragments.detail;

import com.disney.wdpro.facilityui.business.FacilityStatusRule;
import com.disney.wdpro.facilityui.model.SchedulesAndWaitTimesWrapper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class DSPBookingFacilityStatusDelegateAdapter_Factory implements Factory {
    private final Provider<FacilityStatusRule> facilityStatusRuleProvider;
    private final Provider<SchedulesAndWaitTimesWrapper> schedulesAndWaitTimesWrapperProvider;

    public DSPBookingFacilityStatusDelegateAdapter_Factory(Provider<SchedulesAndWaitTimesWrapper> provider, Provider<FacilityStatusRule> provider2) {
        this.schedulesAndWaitTimesWrapperProvider = provider;
        this.facilityStatusRuleProvider = provider2;
    }

    public static DSPBookingFacilityStatusDelegateAdapter_Factory create(Provider<SchedulesAndWaitTimesWrapper> provider, Provider<FacilityStatusRule> provider2) {
        return new DSPBookingFacilityStatusDelegateAdapter_Factory(provider, provider2);
    }

    public static DSPBookingFacilityStatusDelegateAdapter newDSPBookingFacilityStatusDelegateAdapter(SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper, FacilityStatusRule facilityStatusRule) {
        return new DSPBookingFacilityStatusDelegateAdapter(schedulesAndWaitTimesWrapper, facilityStatusRule);
    }

    public static DSPBookingFacilityStatusDelegateAdapter provideInstance(Provider<SchedulesAndWaitTimesWrapper> provider, Provider<FacilityStatusRule> provider2) {
        return new DSPBookingFacilityStatusDelegateAdapter(provider.get(), provider2.get());
    }

    @Override // javax.inject.Provider
    public DSPBookingFacilityStatusDelegateAdapter get() {
        return provideInstance(this.schedulesAndWaitTimesWrapperProvider, this.facilityStatusRuleProvider);
    }
}
