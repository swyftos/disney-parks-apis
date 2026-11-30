package com.disney.wdpro.facilityui.fragments.detail;

import dagger.internal.Factory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityDisneyFastPassServiceDelegateAdapter_Factory implements Factory {
    private static final FacilityDisneyFastPassServiceDelegateAdapter_Factory INSTANCE = new FacilityDisneyFastPassServiceDelegateAdapter_Factory();

    public static FacilityDisneyFastPassServiceDelegateAdapter_Factory create() {
        return INSTANCE;
    }

    public static FacilityDisneyFastPassServiceDelegateAdapter newFacilityDisneyFastPassServiceDelegateAdapter() {
        return new FacilityDisneyFastPassServiceDelegateAdapter();
    }

    public static FacilityDisneyFastPassServiceDelegateAdapter provideInstance() {
        return new FacilityDisneyFastPassServiceDelegateAdapter();
    }

    @Override // javax.inject.Provider
    public FacilityDisneyFastPassServiceDelegateAdapter get() {
        return provideInstance();
    }
}
