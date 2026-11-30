package com.disney.wdpro.facilityui.fragments.detail;

import com.disney.wdpro.commons.Time;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.support.acp.ACPUtils;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityShowTimeDelegateAdapter_Factory implements Factory {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<FacilityUIManager> facilityUIManagerProvider;
    private final Provider<Time> timeProvider;

    public FacilityShowTimeDelegateAdapter_Factory(Provider<Time> provider, Provider<FacilityUIManager> provider2, Provider<ACPUtils> provider3) {
        this.timeProvider = provider;
        this.facilityUIManagerProvider = provider2;
        this.acpUtilsProvider = provider3;
    }

    public static FacilityShowTimeDelegateAdapter_Factory create(Provider<Time> provider, Provider<FacilityUIManager> provider2, Provider<ACPUtils> provider3) {
        return new FacilityShowTimeDelegateAdapter_Factory(provider, provider2, provider3);
    }

    public static FacilityShowTimeDelegateAdapter newFacilityShowTimeDelegateAdapter(Time time, FacilityUIManager facilityUIManager, ACPUtils aCPUtils) {
        return new FacilityShowTimeDelegateAdapter(time, facilityUIManager, aCPUtils);
    }

    public static FacilityShowTimeDelegateAdapter provideInstance(Provider<Time> provider, Provider<FacilityUIManager> provider2, Provider<ACPUtils> provider3) {
        return new FacilityShowTimeDelegateAdapter(provider.get(), provider2.get(), provider3.get());
    }

    @Override // javax.inject.Provider
    public FacilityShowTimeDelegateAdapter get() {
        return provideInstance(this.timeProvider, this.facilityUIManagerProvider, this.acpUtilsProvider);
    }
}
