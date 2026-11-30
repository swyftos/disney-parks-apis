package com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel;

import dagger.internal.Factory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class SHDRDspSharedViewModel_Factory implements Factory {
    private static final SHDRDspSharedViewModel_Factory INSTANCE = new SHDRDspSharedViewModel_Factory();

    public static SHDRDspSharedViewModel_Factory create() {
        return INSTANCE;
    }

    public static SHDRDspSharedViewModel newSHDRDspSharedViewModel() {
        return new SHDRDspSharedViewModel();
    }

    public static SHDRDspSharedViewModel provideInstance() {
        return new SHDRDspSharedViewModel();
    }

    @Override // javax.inject.Provider
    public SHDRDspSharedViewModel get() {
        return provideInstance();
    }
}
