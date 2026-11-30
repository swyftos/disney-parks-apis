package com.disney.wdpro.facilityui.fragments.detail;

import com.disney.wdpro.commons.Time;
import com.disney.wdpro.facilityui.business.FacilityStatusRule;
import com.disney.wdpro.facilityui.model.SchedulesAndWaitTimesWrapper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class BusinessStatusDelegateAdapter_Factory implements Factory {
    private final Provider<FacilityStatusRule> facilityStatusRuleProvider;
    private final Provider<SchedulesAndWaitTimesWrapper> schedulesAndWaitTimesWrapperProvider;
    private final Provider<Time> timeProvider;

    public BusinessStatusDelegateAdapter_Factory(Provider<Time> provider, Provider<FacilityStatusRule> provider2, Provider<SchedulesAndWaitTimesWrapper> provider3) {
        this.timeProvider = provider;
        this.facilityStatusRuleProvider = provider2;
        this.schedulesAndWaitTimesWrapperProvider = provider3;
    }

    public static BusinessStatusDelegateAdapter_Factory create(Provider<Time> provider, Provider<FacilityStatusRule> provider2, Provider<SchedulesAndWaitTimesWrapper> provider3) {
        return new BusinessStatusDelegateAdapter_Factory(provider, provider2, provider3);
    }

    public static BusinessStatusDelegateAdapter newBusinessStatusDelegateAdapter(Time time, FacilityStatusRule facilityStatusRule, SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper) {
        return new BusinessStatusDelegateAdapter(time, facilityStatusRule, schedulesAndWaitTimesWrapper);
    }

    public static BusinessStatusDelegateAdapter provideInstance(Provider<Time> provider, Provider<FacilityStatusRule> provider2, Provider<SchedulesAndWaitTimesWrapper> provider3) {
        return new BusinessStatusDelegateAdapter(provider.get(), provider2.get(), provider3.get());
    }

    @Override // javax.inject.Provider
    public BusinessStatusDelegateAdapter get() {
        return provideInstance(this.timeProvider, this.facilityStatusRuleProvider, this.schedulesAndWaitTimesWrapperProvider);
    }
}
