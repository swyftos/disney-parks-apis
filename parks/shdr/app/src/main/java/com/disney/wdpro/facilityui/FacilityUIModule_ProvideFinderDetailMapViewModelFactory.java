package com.disney.wdpro.facilityui;

import androidx.lifecycle.ViewModel;
import com.disney.wdpro.facilityui.viewmodels.FinderDetailMapViewModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityUIModule_ProvideFinderDetailMapViewModelFactory implements Factory {
    private final Provider<FinderDetailMapViewModel> modelProvider;
    private final FacilityUIModule module;

    public FacilityUIModule_ProvideFinderDetailMapViewModelFactory(FacilityUIModule facilityUIModule, Provider<FinderDetailMapViewModel> provider) {
        this.module = facilityUIModule;
        this.modelProvider = provider;
    }

    public static FacilityUIModule_ProvideFinderDetailMapViewModelFactory create(FacilityUIModule facilityUIModule, Provider<FinderDetailMapViewModel> provider) {
        return new FacilityUIModule_ProvideFinderDetailMapViewModelFactory(facilityUIModule, provider);
    }

    public static ViewModel provideInstance(FacilityUIModule facilityUIModule, Provider<FinderDetailMapViewModel> provider) {
        return proxyProvideFinderDetailMapViewModel(facilityUIModule, provider.get());
    }

    public static ViewModel proxyProvideFinderDetailMapViewModel(FacilityUIModule facilityUIModule, FinderDetailMapViewModel finderDetailMapViewModel) {
        return (ViewModel) Preconditions.checkNotNull(facilityUIModule.provideFinderDetailMapViewModel(finderDetailMapViewModel), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public ViewModel get() {
        return provideInstance(this.module, this.modelProvider);
    }
}
