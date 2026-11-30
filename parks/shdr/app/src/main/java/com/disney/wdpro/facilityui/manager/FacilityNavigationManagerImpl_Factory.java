package com.disney.wdpro.facilityui.manager;

import android.content.Context;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.support.acp.ACPUtils;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityNavigationManagerImpl_Factory implements Factory {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<Context> contextProvider;
    private final Provider<FacilityDAO> facilityDAOProvider;
    private final Provider<FacilityUIManager> facilityUIManagerProvider;
    private final Provider<Time> timeProvider;

    public FacilityNavigationManagerImpl_Factory(Provider<Context> provider, Provider<Time> provider2, Provider<ACPUtils> provider3, Provider<FacilityDAO> provider4, Provider<FacilityUIManager> provider5) {
        this.contextProvider = provider;
        this.timeProvider = provider2;
        this.acpUtilsProvider = provider3;
        this.facilityDAOProvider = provider4;
        this.facilityUIManagerProvider = provider5;
    }

    public static FacilityNavigationManagerImpl_Factory create(Provider<Context> provider, Provider<Time> provider2, Provider<ACPUtils> provider3, Provider<FacilityDAO> provider4, Provider<FacilityUIManager> provider5) {
        return new FacilityNavigationManagerImpl_Factory(provider, provider2, provider3, provider4, provider5);
    }

    public static FacilityNavigationManagerImpl newFacilityNavigationManagerImpl(Context context, Time time, ACPUtils aCPUtils, FacilityDAO facilityDAO, FacilityUIManager facilityUIManager) {
        return new FacilityNavigationManagerImpl(context, time, aCPUtils, facilityDAO, facilityUIManager);
    }

    public static FacilityNavigationManagerImpl provideInstance(Provider<Context> provider, Provider<Time> provider2, Provider<ACPUtils> provider3, Provider<FacilityDAO> provider4, Provider<FacilityUIManager> provider5) {
        return new FacilityNavigationManagerImpl(provider.get(), provider2.get(), provider3.get(), provider4.get(), provider5.get());
    }

    @Override // javax.inject.Provider
    public FacilityNavigationManagerImpl get() {
        return provideInstance(this.contextProvider, this.timeProvider, this.acpUtilsProvider, this.facilityDAOProvider, this.facilityUIManagerProvider);
    }
}
