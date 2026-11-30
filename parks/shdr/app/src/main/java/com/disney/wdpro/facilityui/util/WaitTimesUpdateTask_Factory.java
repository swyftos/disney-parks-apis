package com.disney.wdpro.facilityui.util;

import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.Bus;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class WaitTimesUpdateTask_Factory implements Factory {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<Bus> busProvider;
    private final Provider<FacilityUIManager> facilityUIManagerProvider;

    public WaitTimesUpdateTask_Factory(Provider<FacilityUIManager> provider, Provider<Bus> provider2, Provider<ACPUtils> provider3) {
        this.facilityUIManagerProvider = provider;
        this.busProvider = provider2;
        this.acpUtilsProvider = provider3;
    }

    public static WaitTimesUpdateTask_Factory create(Provider<FacilityUIManager> provider, Provider<Bus> provider2, Provider<ACPUtils> provider3) {
        return new WaitTimesUpdateTask_Factory(provider, provider2, provider3);
    }

    public static WaitTimesUpdateTask newWaitTimesUpdateTask(FacilityUIManager facilityUIManager, Bus bus, ACPUtils aCPUtils) {
        return new WaitTimesUpdateTask(facilityUIManager, bus, aCPUtils);
    }

    public static WaitTimesUpdateTask provideInstance(Provider<FacilityUIManager> provider, Provider<Bus> provider2, Provider<ACPUtils> provider3) {
        return new WaitTimesUpdateTask(provider.get(), provider2.get(), provider3.get());
    }

    @Override // javax.inject.Provider
    public WaitTimesUpdateTask get() {
        return provideInstance(this.facilityUIManagerProvider, this.busProvider, this.acpUtilsProvider);
    }
}
