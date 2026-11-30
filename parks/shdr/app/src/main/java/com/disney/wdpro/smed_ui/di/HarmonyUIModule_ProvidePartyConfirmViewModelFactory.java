package com.disney.wdpro.smed_ui.di;

import androidx.lifecycle.ViewModel;
import com.disney.wdpro.smed_ui.ui.activities.PartyConfirmViewModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class HarmonyUIModule_ProvidePartyConfirmViewModelFactory implements Factory {
    private final Provider<PartyConfirmViewModel> modelProvider;
    private final HarmonyUIModule module;

    public HarmonyUIModule_ProvidePartyConfirmViewModelFactory(HarmonyUIModule harmonyUIModule, Provider<PartyConfirmViewModel> provider) {
        this.module = harmonyUIModule;
        this.modelProvider = provider;
    }

    public static HarmonyUIModule_ProvidePartyConfirmViewModelFactory create(HarmonyUIModule harmonyUIModule, Provider<PartyConfirmViewModel> provider) {
        return new HarmonyUIModule_ProvidePartyConfirmViewModelFactory(harmonyUIModule, provider);
    }

    public static ViewModel provideInstance(HarmonyUIModule harmonyUIModule, Provider<PartyConfirmViewModel> provider) {
        return proxyProvidePartyConfirmViewModel(harmonyUIModule, provider.get());
    }

    public static ViewModel proxyProvidePartyConfirmViewModel(HarmonyUIModule harmonyUIModule, PartyConfirmViewModel partyConfirmViewModel) {
        return (ViewModel) Preconditions.checkNotNull(harmonyUIModule.providePartyConfirmViewModel(partyConfirmViewModel), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public ViewModel get() {
        return provideInstance(this.module, this.modelProvider);
    }
}
