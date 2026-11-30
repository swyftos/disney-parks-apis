package com.disney.wdpro.facilityui;

import androidx.lifecycle.ViewModel;
import com.disney.wdpro.facilityui.viewmodels.FinderViewModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityUIModule_ProvideFinderViewModelFactory implements Factory {
    private final Provider<FinderViewModel> modelProvider;
    private final FacilityUIModule module;

    public FacilityUIModule_ProvideFinderViewModelFactory(FacilityUIModule facilityUIModule, Provider<FinderViewModel> provider) {
        this.module = facilityUIModule;
        this.modelProvider = provider;
    }

    public static FacilityUIModule_ProvideFinderViewModelFactory create(FacilityUIModule facilityUIModule, Provider<FinderViewModel> provider) {
        return new FacilityUIModule_ProvideFinderViewModelFactory(facilityUIModule, provider);
    }

    public static ViewModel provideInstance(FacilityUIModule facilityUIModule, Provider<FinderViewModel> provider) {
        return proxyProvideFinderViewModel(facilityUIModule, provider.get());
    }

    public static ViewModel proxyProvideFinderViewModel(FacilityUIModule facilityUIModule, FinderViewModel finderViewModel) {
        return (ViewModel) Preconditions.checkNotNull(facilityUIModule.provideFinderViewModel(finderViewModel), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public ViewModel get() {
        return provideInstance(this.module, this.modelProvider);
    }
}
