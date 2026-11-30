package com.disney.wdpro.park.tangram.widget;

import com.disney.wdpro.facility.dao.FacilityDAO;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class TrisectionCellWrapper_MembersInjector implements MembersInjector {
    private final Provider<FacilityDAO> facilityDAOProvider;

    public TrisectionCellWrapper_MembersInjector(Provider<FacilityDAO> provider) {
        this.facilityDAOProvider = provider;
    }

    public static MembersInjector create(Provider<FacilityDAO> provider) {
        return new TrisectionCellWrapper_MembersInjector(provider);
    }

    public static void injectFacilityDAO(TrisectionCellWrapper trisectionCellWrapper, FacilityDAO facilityDAO) {
        trisectionCellWrapper.facilityDAO = facilityDAO;
    }

    public void injectMembers(TrisectionCellWrapper trisectionCellWrapper) {
        injectFacilityDAO(trisectionCellWrapper, this.facilityDAOProvider.get());
    }
}
