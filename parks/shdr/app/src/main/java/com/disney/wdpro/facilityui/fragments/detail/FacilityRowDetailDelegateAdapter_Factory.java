package com.disney.wdpro.facilityui.fragments.detail;

import dagger.internal.Factory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityRowDetailDelegateAdapter_Factory implements Factory {
    private static final FacilityRowDetailDelegateAdapter_Factory INSTANCE = new FacilityRowDetailDelegateAdapter_Factory();

    public static FacilityRowDetailDelegateAdapter_Factory create() {
        return INSTANCE;
    }

    public static FacilityRowDetailDelegateAdapter newFacilityRowDetailDelegateAdapter() {
        return new FacilityRowDetailDelegateAdapter();
    }

    public static FacilityRowDetailDelegateAdapter provideInstance() {
        return new FacilityRowDetailDelegateAdapter();
    }

    @Override // javax.inject.Provider
    public FacilityRowDetailDelegateAdapter get() {
        return provideInstance();
    }
}
