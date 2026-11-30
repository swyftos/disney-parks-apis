package com.disney.wdpro.facilityui.viewmodels;

import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.facilityui.manager.FacilityNavigationManager;
import com.disney.wdpro.facilityui.manager.FacilityTypeContainer;
import com.disney.wdpro.facilityui.manager.FacilityUIManagerImpl;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class NavigationViewModel_Factory implements Factory {
    private final Provider<FacilityDAO> facilityDAOProvider;
    private final Provider<FacilityNavigationManager> facilityNavigationManagerProvider;
    private final Provider<FacilityTypeContainer> facilityTypeContainerProvider;
    private final Provider<FacilityUIManagerImpl> facilityUIManagerProvider;

    public NavigationViewModel_Factory(Provider<FacilityNavigationManager> provider, Provider<FacilityDAO> provider2, Provider<FacilityTypeContainer> provider3, Provider<FacilityUIManagerImpl> provider4) {
        this.facilityNavigationManagerProvider = provider;
        this.facilityDAOProvider = provider2;
        this.facilityTypeContainerProvider = provider3;
        this.facilityUIManagerProvider = provider4;
    }

    public static NavigationViewModel_Factory create(Provider<FacilityNavigationManager> provider, Provider<FacilityDAO> provider2, Provider<FacilityTypeContainer> provider3, Provider<FacilityUIManagerImpl> provider4) {
        return new NavigationViewModel_Factory(provider, provider2, provider3, provider4);
    }

    public static NavigationViewModel newNavigationViewModel(FacilityNavigationManager facilityNavigationManager, FacilityDAO facilityDAO, FacilityTypeContainer facilityTypeContainer, FacilityUIManagerImpl facilityUIManagerImpl) {
        return new NavigationViewModel(facilityNavigationManager, facilityDAO, facilityTypeContainer, facilityUIManagerImpl);
    }

    public static NavigationViewModel provideInstance(Provider<FacilityNavigationManager> provider, Provider<FacilityDAO> provider2, Provider<FacilityTypeContainer> provider3, Provider<FacilityUIManagerImpl> provider4) {
        return new NavigationViewModel(provider.get(), provider2.get(), provider3.get(), provider4.get());
    }

    @Override // javax.inject.Provider
    public NavigationViewModel get() {
        return provideInstance(this.facilityNavigationManagerProvider, this.facilityDAOProvider, this.facilityTypeContainerProvider, this.facilityUIManagerProvider);
    }
}
