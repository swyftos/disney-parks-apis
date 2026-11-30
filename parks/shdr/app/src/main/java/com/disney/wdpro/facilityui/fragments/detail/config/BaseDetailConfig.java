package com.disney.wdpro.facilityui.fragments.detail.config;

import com.disney.wdpro.facilityui.fragments.detail.config.data.FacilityDetailsProvider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public abstract class BaseDetailConfig implements DetailScreenConfig {
    protected final FacilityDetailsProvider provider;

    public BaseDetailConfig(FacilityDetailsProvider facilityDetailsProvider) {
        this.provider = facilityDetailsProvider;
    }

    @Override // com.disney.wdpro.facilityui.fragments.detail.config.DetailScreenConfig
    public FacilityDetailsProvider getDataProvider() {
        return this.provider;
    }
}
