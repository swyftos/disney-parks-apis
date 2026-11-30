package com.disney.wdpro.facilityui.fragments.detail.cta;

import android.content.Context;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.facilityui.business.FacilityStatusRule;
import com.disney.wdpro.facilityui.model.SchedulesAndWaitTimesWrapper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class WaitTimeViewProviderImpl_Factory implements Factory {
    private final Provider<Context> contextProvider;
    private final Provider<FacilityStatusRule> facilityStatusRuleProvider;
    private final Provider<SchedulesAndWaitTimesWrapper> schedulesAndWaitTimesWrapperProvider;
    private final Provider<Time> timeProvider;

    public WaitTimeViewProviderImpl_Factory(Provider<SchedulesAndWaitTimesWrapper> provider, Provider<Context> provider2, Provider<FacilityStatusRule> provider3, Provider<Time> provider4) {
        this.schedulesAndWaitTimesWrapperProvider = provider;
        this.contextProvider = provider2;
        this.facilityStatusRuleProvider = provider3;
        this.timeProvider = provider4;
    }

    public static WaitTimeViewProviderImpl_Factory create(Provider<SchedulesAndWaitTimesWrapper> provider, Provider<Context> provider2, Provider<FacilityStatusRule> provider3, Provider<Time> provider4) {
        return new WaitTimeViewProviderImpl_Factory(provider, provider2, provider3, provider4);
    }

    public static WaitTimeViewProviderImpl newWaitTimeViewProviderImpl(SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper, Context context, FacilityStatusRule facilityStatusRule, Time time) {
        return new WaitTimeViewProviderImpl(schedulesAndWaitTimesWrapper, context, facilityStatusRule, time);
    }

    public static WaitTimeViewProviderImpl provideInstance(Provider<SchedulesAndWaitTimesWrapper> provider, Provider<Context> provider2, Provider<FacilityStatusRule> provider3, Provider<Time> provider4) {
        return new WaitTimeViewProviderImpl(provider.get(), provider2.get(), provider3.get(), provider4.get());
    }

    @Override // javax.inject.Provider
    public WaitTimeViewProviderImpl get() {
        return provideInstance(this.schedulesAndWaitTimesWrapperProvider, this.contextProvider, this.facilityStatusRuleProvider, this.timeProvider);
    }
}
