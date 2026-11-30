package com.disney.wdpro.facilityui.util;

import com.disney.wdpro.facility.dao.FacilityDAO;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class WaitTimeReversalSort_MembersInjector implements MembersInjector {
    private final Provider<FacilityDAO> facilityDAOProvider;

    public WaitTimeReversalSort_MembersInjector(Provider<FacilityDAO> provider) {
        this.facilityDAOProvider = provider;
    }

    public static MembersInjector create(Provider<FacilityDAO> provider) {
        return new WaitTimeReversalSort_MembersInjector(provider);
    }

    public static void injectFacilityDAO(WaitTimeReversalSort waitTimeReversalSort, FacilityDAO facilityDAO) {
        waitTimeReversalSort.facilityDAO = facilityDAO;
    }

    public void injectMembers(WaitTimeReversalSort waitTimeReversalSort) {
        injectFacilityDAO(waitTimeReversalSort, this.facilityDAOProvider.get());
    }
}
