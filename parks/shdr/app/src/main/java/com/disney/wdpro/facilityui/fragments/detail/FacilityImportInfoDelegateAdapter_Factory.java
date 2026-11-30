package com.disney.wdpro.facilityui.fragments.detail;

import dagger.internal.Factory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityImportInfoDelegateAdapter_Factory implements Factory {
    private static final FacilityImportInfoDelegateAdapter_Factory INSTANCE = new FacilityImportInfoDelegateAdapter_Factory();

    public static FacilityImportInfoDelegateAdapter_Factory create() {
        return INSTANCE;
    }

    public static FacilityImportInfoDelegateAdapter newFacilityImportInfoDelegateAdapter() {
        return new FacilityImportInfoDelegateAdapter();
    }

    public static FacilityImportInfoDelegateAdapter provideInstance() {
        return new FacilityImportInfoDelegateAdapter();
    }

    @Override // javax.inject.Provider
    public FacilityImportInfoDelegateAdapter get() {
        return provideInstance();
    }
}
