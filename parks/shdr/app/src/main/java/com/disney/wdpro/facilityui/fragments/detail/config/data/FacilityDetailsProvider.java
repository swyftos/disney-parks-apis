package com.disney.wdpro.facilityui.fragments.detail.config.data;

import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.model.FinderItem;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface FacilityDetailsProvider<T extends FinderItem> {

    public static class DefaultFacilityDetailsProvider implements FacilityDetailsProvider<FinderItem> {
        private final FacilityUIManager facilityUIManager;

        @Inject
        public DefaultFacilityDetailsProvider(FacilityUIManager facilityUIManager) {
            this.facilityUIManager = facilityUIManager;
        }

        @Override // com.disney.wdpro.facilityui.fragments.detail.config.data.FacilityDetailsProvider
        public void getInformation(FinderItem finderItem) {
            this.facilityUIManager.fetchFacilityInformation(finderItem);
        }
    }

    void getInformation(T t);
}
