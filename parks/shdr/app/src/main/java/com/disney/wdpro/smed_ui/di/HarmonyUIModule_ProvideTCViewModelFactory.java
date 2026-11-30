package com.disney.wdpro.smed_ui.di;

import androidx.lifecycle.ViewModel;
import com.disney.wdpro.smed_ui.ui.fragment.TCViewModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class HarmonyUIModule_ProvideTCViewModelFactory implements Factory {
    private final Provider<TCViewModel> modelProvider;
    private final HarmonyUIModule module;

    public HarmonyUIModule_ProvideTCViewModelFactory(HarmonyUIModule harmonyUIModule, Provider<TCViewModel> provider) {
        this.module = harmonyUIModule;
        this.modelProvider = provider;
    }

    public static HarmonyUIModule_ProvideTCViewModelFactory create(HarmonyUIModule harmonyUIModule, Provider<TCViewModel> provider) {
        return new HarmonyUIModule_ProvideTCViewModelFactory(harmonyUIModule, provider);
    }

    public static ViewModel provideInstance(HarmonyUIModule harmonyUIModule, Provider<TCViewModel> provider) {
        return proxyProvideTCViewModel(harmonyUIModule, provider.get());
    }

    public static ViewModel proxyProvideTCViewModel(HarmonyUIModule harmonyUIModule, TCViewModel tCViewModel) {
        return (ViewModel) Preconditions.checkNotNull(harmonyUIModule.provideTCViewModel(tCViewModel), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public ViewModel get() {
        return provideInstance(this.module, this.modelProvider);
    }
}
