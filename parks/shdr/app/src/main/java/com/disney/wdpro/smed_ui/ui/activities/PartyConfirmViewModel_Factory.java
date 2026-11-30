package com.disney.wdpro.smed_ui.ui.activities;

import com.disney.wdpro.support.acp.ACPUtils;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class PartyConfirmViewModel_Factory implements Factory {
    private final Provider<ACPUtils> acpUtilsProvider;

    public PartyConfirmViewModel_Factory(Provider<ACPUtils> provider) {
        this.acpUtilsProvider = provider;
    }

    public static PartyConfirmViewModel_Factory create(Provider<ACPUtils> provider) {
        return new PartyConfirmViewModel_Factory(provider);
    }

    public static PartyConfirmViewModel newPartyConfirmViewModel(ACPUtils aCPUtils) {
        return new PartyConfirmViewModel(aCPUtils);
    }

    public static PartyConfirmViewModel provideInstance(Provider<ACPUtils> provider) {
        return new PartyConfirmViewModel(provider.get());
    }

    @Override // javax.inject.Provider
    public PartyConfirmViewModel get() {
        return provideInstance(this.acpUtilsProvider);
    }
}
