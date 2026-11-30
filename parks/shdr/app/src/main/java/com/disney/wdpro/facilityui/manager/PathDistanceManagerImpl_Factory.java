package com.disney.wdpro.facilityui.manager;

import com.disney.wdpro.facility.business.PathDistanceApiClientImpl;
import com.disney.wdpro.facility.dao.FacilityDAO;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class PathDistanceManagerImpl_Factory implements Factory {
    private final Provider<FacilityDAO> facilityDAOProvider;
    private final Provider<PathDistanceApiClientImpl> pathDistanceApiClientProvider;

    public PathDistanceManagerImpl_Factory(Provider<FacilityDAO> provider, Provider<PathDistanceApiClientImpl> provider2) {
        this.facilityDAOProvider = provider;
        this.pathDistanceApiClientProvider = provider2;
    }

    public static PathDistanceManagerImpl_Factory create(Provider<FacilityDAO> provider, Provider<PathDistanceApiClientImpl> provider2) {
        return new PathDistanceManagerImpl_Factory(provider, provider2);
    }

    public static PathDistanceManagerImpl newPathDistanceManagerImpl(FacilityDAO facilityDAO, PathDistanceApiClientImpl pathDistanceApiClientImpl) {
        return new PathDistanceManagerImpl(facilityDAO, pathDistanceApiClientImpl);
    }

    public static PathDistanceManagerImpl provideInstance(Provider<FacilityDAO> provider, Provider<PathDistanceApiClientImpl> provider2) {
        return new PathDistanceManagerImpl(provider.get(), provider2.get());
    }

    @Override // javax.inject.Provider
    public PathDistanceManagerImpl get() {
        return provideInstance(this.facilityDAOProvider, this.pathDistanceApiClientProvider);
    }
}
