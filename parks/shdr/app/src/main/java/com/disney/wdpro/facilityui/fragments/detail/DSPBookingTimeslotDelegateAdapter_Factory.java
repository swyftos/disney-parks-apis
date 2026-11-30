package com.disney.wdpro.facilityui.fragments.detail;

import dagger.internal.Factory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class DSPBookingTimeslotDelegateAdapter_Factory implements Factory {
    private static final DSPBookingTimeslotDelegateAdapter_Factory INSTANCE = new DSPBookingTimeslotDelegateAdapter_Factory();

    public static DSPBookingTimeslotDelegateAdapter_Factory create() {
        return INSTANCE;
    }

    public static DSPBookingTimeslotDelegateAdapter newDSPBookingTimeslotDelegateAdapter() {
        return new DSPBookingTimeslotDelegateAdapter();
    }

    public static DSPBookingTimeslotDelegateAdapter provideInstance() {
        return new DSPBookingTimeslotDelegateAdapter();
    }

    @Override // javax.inject.Provider
    public DSPBookingTimeslotDelegateAdapter get() {
        return provideInstance();
    }
}
