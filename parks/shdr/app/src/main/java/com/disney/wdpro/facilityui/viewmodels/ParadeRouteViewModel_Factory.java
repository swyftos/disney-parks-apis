package com.disney.wdpro.facilityui.viewmodels;

import com.disney.wdpro.facilityui.manager.FacilityNavigationManager;
import com.disney.wdpro.support.acp.ACPUtils;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ParadeRouteViewModel_Factory implements Factory {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<FacilityNavigationManager> facilityNavigationManagerProvider;

    public ParadeRouteViewModel_Factory(Provider<FacilityNavigationManager> provider, Provider<ACPUtils> provider2) {
        this.facilityNavigationManagerProvider = provider;
        this.acpUtilsProvider = provider2;
    }

    public static ParadeRouteViewModel_Factory create(Provider<FacilityNavigationManager> provider, Provider<ACPUtils> provider2) {
        return new ParadeRouteViewModel_Factory(provider, provider2);
    }

    public static ParadeRouteViewModel newParadeRouteViewModel(FacilityNavigationManager facilityNavigationManager, ACPUtils aCPUtils) {
        return new ParadeRouteViewModel(facilityNavigationManager, aCPUtils);
    }

    public static ParadeRouteViewModel provideInstance(Provider<FacilityNavigationManager> provider, Provider<ACPUtils> provider2) {
        return new ParadeRouteViewModel(provider.get(), provider2.get());
    }

    @Override // javax.inject.Provider
    public ParadeRouteViewModel get() {
        return provideInstance(this.facilityNavigationManagerProvider, this.acpUtilsProvider);
    }
}
