package com.disney.wdpro.dlr.fastpass_lib;

import androidx.lifecycle.ViewModel;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRCreatePartyViewModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class DLRFastPassUIModule_ProvideSHDRCreatePartyViewModelFactory implements Factory {
    private final Provider<SHDRCreatePartyViewModel> modelProvider;
    private final DLRFastPassUIModule module;

    public DLRFastPassUIModule_ProvideSHDRCreatePartyViewModelFactory(DLRFastPassUIModule dLRFastPassUIModule, Provider<SHDRCreatePartyViewModel> provider) {
        this.module = dLRFastPassUIModule;
        this.modelProvider = provider;
    }

    public static DLRFastPassUIModule_ProvideSHDRCreatePartyViewModelFactory create(DLRFastPassUIModule dLRFastPassUIModule, Provider<SHDRCreatePartyViewModel> provider) {
        return new DLRFastPassUIModule_ProvideSHDRCreatePartyViewModelFactory(dLRFastPassUIModule, provider);
    }

    public static ViewModel provideInstance(DLRFastPassUIModule dLRFastPassUIModule, Provider<SHDRCreatePartyViewModel> provider) {
        return proxyProvideSHDRCreatePartyViewModel(dLRFastPassUIModule, provider.get());
    }

    public static ViewModel proxyProvideSHDRCreatePartyViewModel(DLRFastPassUIModule dLRFastPassUIModule, SHDRCreatePartyViewModel sHDRCreatePartyViewModel) {
        return (ViewModel) Preconditions.checkNotNull(dLRFastPassUIModule.provideSHDRCreatePartyViewModel(sHDRCreatePartyViewModel), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public ViewModel get() {
        return provideInstance(this.module, this.modelProvider);
    }
}
