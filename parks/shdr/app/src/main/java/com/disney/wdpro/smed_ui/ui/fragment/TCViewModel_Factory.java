package com.disney.wdpro.smed_ui.ui.fragment;

import com.disney.wdpro.support.acp.ACPUtils;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class TCViewModel_Factory implements Factory {
    private final Provider<ACPUtils> acpUtilsProvider;

    public TCViewModel_Factory(Provider<ACPUtils> provider) {
        this.acpUtilsProvider = provider;
    }

    public static TCViewModel_Factory create(Provider<ACPUtils> provider) {
        return new TCViewModel_Factory(provider);
    }

    public static TCViewModel newTCViewModel(ACPUtils aCPUtils) {
        return new TCViewModel(aCPUtils);
    }

    public static TCViewModel provideInstance(Provider<ACPUtils> provider) {
        return new TCViewModel(provider.get());
    }

    @Override // javax.inject.Provider
    public TCViewModel get() {
        return provideInstance(this.acpUtilsProvider);
    }
}
