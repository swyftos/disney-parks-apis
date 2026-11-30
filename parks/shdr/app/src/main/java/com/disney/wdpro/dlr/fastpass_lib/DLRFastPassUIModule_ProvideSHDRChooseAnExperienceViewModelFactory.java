package com.disney.wdpro.dlr.fastpass_lib;

import androidx.lifecycle.ViewModel;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRChooseAnExperienceViewModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class DLRFastPassUIModule_ProvideSHDRChooseAnExperienceViewModelFactory implements Factory {
    private final Provider<SHDRChooseAnExperienceViewModel> modelProvider;
    private final DLRFastPassUIModule module;

    public DLRFastPassUIModule_ProvideSHDRChooseAnExperienceViewModelFactory(DLRFastPassUIModule dLRFastPassUIModule, Provider<SHDRChooseAnExperienceViewModel> provider) {
        this.module = dLRFastPassUIModule;
        this.modelProvider = provider;
    }

    public static DLRFastPassUIModule_ProvideSHDRChooseAnExperienceViewModelFactory create(DLRFastPassUIModule dLRFastPassUIModule, Provider<SHDRChooseAnExperienceViewModel> provider) {
        return new DLRFastPassUIModule_ProvideSHDRChooseAnExperienceViewModelFactory(dLRFastPassUIModule, provider);
    }

    public static ViewModel provideInstance(DLRFastPassUIModule dLRFastPassUIModule, Provider<SHDRChooseAnExperienceViewModel> provider) {
        return proxyProvideSHDRChooseAnExperienceViewModel(dLRFastPassUIModule, provider.get());
    }

    public static ViewModel proxyProvideSHDRChooseAnExperienceViewModel(DLRFastPassUIModule dLRFastPassUIModule, SHDRChooseAnExperienceViewModel sHDRChooseAnExperienceViewModel) {
        return (ViewModel) Preconditions.checkNotNull(dLRFastPassUIModule.provideSHDRChooseAnExperienceViewModel(sHDRChooseAnExperienceViewModel), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public ViewModel get() {
        return provideInstance(this.module, this.modelProvider);
    }
}
