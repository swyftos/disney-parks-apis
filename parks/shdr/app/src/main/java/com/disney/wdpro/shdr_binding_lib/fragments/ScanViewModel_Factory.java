package com.disney.wdpro.shdr_binding_lib.fragments;

import com.disney.wdpro.support.acp.ACPUtils;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ScanViewModel_Factory implements Factory {
    private final Provider<ACPUtils> acpUtilsProvider;

    public ScanViewModel_Factory(Provider<ACPUtils> provider) {
        this.acpUtilsProvider = provider;
    }

    public static ScanViewModel_Factory create(Provider<ACPUtils> provider) {
        return new ScanViewModel_Factory(provider);
    }

    public static ScanViewModel newScanViewModel(ACPUtils aCPUtils) {
        return new ScanViewModel(aCPUtils);
    }

    public static ScanViewModel provideInstance(Provider<ACPUtils> provider) {
        return new ScanViewModel(provider.get());
    }

    @Override // javax.inject.Provider
    public ScanViewModel get() {
        return provideInstance(this.acpUtilsProvider);
    }
}
