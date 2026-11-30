package com.disney.wdpro.facilityui.fragments.detail;

import com.disney.wdpro.facilityui.business.FacilityStatusRule;
import com.disney.wdpro.facilityui.model.SchedulesAndWaitTimesWrapper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityWaitTimeAdapter_Factory implements Factory {
    private final Provider<FacilityStatusRule> facilityStatusRuleProvider;
    private final Provider<SchedulesAndWaitTimesWrapper> schedulesAndWaitTimesWrapperProvider;

    public FacilityWaitTimeAdapter_Factory(Provider<SchedulesAndWaitTimesWrapper> provider, Provider<FacilityStatusRule> provider2) {
        this.schedulesAndWaitTimesWrapperProvider = provider;
        this.facilityStatusRuleProvider = provider2;
    }

    public static FacilityWaitTimeAdapter_Factory create(Provider<SchedulesAndWaitTimesWrapper> provider, Provider<FacilityStatusRule> provider2) {
        return new FacilityWaitTimeAdapter_Factory(provider, provider2);
    }

    public static FacilityWaitTimeAdapter newFacilityWaitTimeAdapter(SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper, FacilityStatusRule facilityStatusRule) {
        return new FacilityWaitTimeAdapter(schedulesAndWaitTimesWrapper, facilityStatusRule);
    }

    public static FacilityWaitTimeAdapter provideInstance(Provider<SchedulesAndWaitTimesWrapper> provider, Provider<FacilityStatusRule> provider2) {
        return new FacilityWaitTimeAdapter(provider.get(), provider2.get());
    }

    @Override // javax.inject.Provider
    public FacilityWaitTimeAdapter get() {
        return provideInstance(this.schedulesAndWaitTimesWrapperProvider, this.facilityStatusRuleProvider);
    }
}
