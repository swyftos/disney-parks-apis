package com.disney.wdpro.dlr.fastpass_lib;

import androidx.lifecycle.ViewModel;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRExperienceDetailViewModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class DLRFastPassUIModule_ProvideSHDRExperienceDetailViewModelFactory implements Factory {
    private final Provider<SHDRExperienceDetailViewModel> modelProvider;
    private final DLRFastPassUIModule module;

    public DLRFastPassUIModule_ProvideSHDRExperienceDetailViewModelFactory(DLRFastPassUIModule dLRFastPassUIModule, Provider<SHDRExperienceDetailViewModel> provider) {
        this.module = dLRFastPassUIModule;
        this.modelProvider = provider;
    }

    public static DLRFastPassUIModule_ProvideSHDRExperienceDetailViewModelFactory create(DLRFastPassUIModule dLRFastPassUIModule, Provider<SHDRExperienceDetailViewModel> provider) {
        return new DLRFastPassUIModule_ProvideSHDRExperienceDetailViewModelFactory(dLRFastPassUIModule, provider);
    }

    public static ViewModel provideInstance(DLRFastPassUIModule dLRFastPassUIModule, Provider<SHDRExperienceDetailViewModel> provider) {
        return proxyProvideSHDRExperienceDetailViewModel(dLRFastPassUIModule, provider.get());
    }

    public static ViewModel proxyProvideSHDRExperienceDetailViewModel(DLRFastPassUIModule dLRFastPassUIModule, SHDRExperienceDetailViewModel sHDRExperienceDetailViewModel) {
        return (ViewModel) Preconditions.checkNotNull(dLRFastPassUIModule.provideSHDRExperienceDetailViewModel(sHDRExperienceDetailViewModel), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public ViewModel get() {
        return provideInstance(this.module, this.modelProvider);
    }
}
