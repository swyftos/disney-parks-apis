package com.disney.wdpro.facilityui;

import com.disney.wdpro.facilityui.business.FacilityStatusRule;
import com.disney.wdpro.facilityui.model.SchedulesAndWaitTimesWrapper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityUIModule_ProvidesSchedulesAndWaitTimesWrapperFactory implements Factory {
    private final Provider<FacilityStatusRule> facilityStatusRuleProvider;
    private final FacilityUIModule module;

    public FacilityUIModule_ProvidesSchedulesAndWaitTimesWrapperFactory(FacilityUIModule facilityUIModule, Provider<FacilityStatusRule> provider) {
        this.module = facilityUIModule;
        this.facilityStatusRuleProvider = provider;
    }

    public static FacilityUIModule_ProvidesSchedulesAndWaitTimesWrapperFactory create(FacilityUIModule facilityUIModule, Provider<FacilityStatusRule> provider) {
        return new FacilityUIModule_ProvidesSchedulesAndWaitTimesWrapperFactory(facilityUIModule, provider);
    }

    public static SchedulesAndWaitTimesWrapper provideInstance(FacilityUIModule facilityUIModule, Provider<FacilityStatusRule> provider) {
        return proxyProvidesSchedulesAndWaitTimesWrapper(facilityUIModule, provider.get());
    }

    public static SchedulesAndWaitTimesWrapper proxyProvidesSchedulesAndWaitTimesWrapper(FacilityUIModule facilityUIModule, FacilityStatusRule facilityStatusRule) {
        return (SchedulesAndWaitTimesWrapper) Preconditions.checkNotNull(facilityUIModule.providesSchedulesAndWaitTimesWrapper(facilityStatusRule), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public SchedulesAndWaitTimesWrapper get() {
        return provideInstance(this.module, this.facilityStatusRuleProvider);
    }
}
