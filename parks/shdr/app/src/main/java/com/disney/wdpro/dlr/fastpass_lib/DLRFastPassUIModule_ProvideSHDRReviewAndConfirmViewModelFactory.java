package com.disney.wdpro.dlr.fastpass_lib;

import androidx.lifecycle.ViewModel;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRReviewAndConfirmViewModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class DLRFastPassUIModule_ProvideSHDRReviewAndConfirmViewModelFactory implements Factory {
    private final Provider<SHDRReviewAndConfirmViewModel> modelProvider;
    private final DLRFastPassUIModule module;

    public DLRFastPassUIModule_ProvideSHDRReviewAndConfirmViewModelFactory(DLRFastPassUIModule dLRFastPassUIModule, Provider<SHDRReviewAndConfirmViewModel> provider) {
        this.module = dLRFastPassUIModule;
        this.modelProvider = provider;
    }

    public static DLRFastPassUIModule_ProvideSHDRReviewAndConfirmViewModelFactory create(DLRFastPassUIModule dLRFastPassUIModule, Provider<SHDRReviewAndConfirmViewModel> provider) {
        return new DLRFastPassUIModule_ProvideSHDRReviewAndConfirmViewModelFactory(dLRFastPassUIModule, provider);
    }

    public static ViewModel provideInstance(DLRFastPassUIModule dLRFastPassUIModule, Provider<SHDRReviewAndConfirmViewModel> provider) {
        return proxyProvideSHDRReviewAndConfirmViewModel(dLRFastPassUIModule, provider.get());
    }

    public static ViewModel proxyProvideSHDRReviewAndConfirmViewModel(DLRFastPassUIModule dLRFastPassUIModule, SHDRReviewAndConfirmViewModel sHDRReviewAndConfirmViewModel) {
        return (ViewModel) Preconditions.checkNotNull(dLRFastPassUIModule.provideSHDRReviewAndConfirmViewModel(sHDRReviewAndConfirmViewModel), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public ViewModel get() {
        return provideInstance(this.module, this.modelProvider);
    }
}
