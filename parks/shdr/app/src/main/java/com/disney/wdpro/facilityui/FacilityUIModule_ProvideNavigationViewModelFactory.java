package com.disney.wdpro.facilityui;

import androidx.lifecycle.ViewModel;
import com.disney.wdpro.facilityui.viewmodels.NavigationViewModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityUIModule_ProvideNavigationViewModelFactory implements Factory {
    private final Provider<NavigationViewModel> modelProvider;
    private final FacilityUIModule module;

    public FacilityUIModule_ProvideNavigationViewModelFactory(FacilityUIModule facilityUIModule, Provider<NavigationViewModel> provider) {
        this.module = facilityUIModule;
        this.modelProvider = provider;
    }

    public static FacilityUIModule_ProvideNavigationViewModelFactory create(FacilityUIModule facilityUIModule, Provider<NavigationViewModel> provider) {
        return new FacilityUIModule_ProvideNavigationViewModelFactory(facilityUIModule, provider);
    }

    public static ViewModel provideInstance(FacilityUIModule facilityUIModule, Provider<NavigationViewModel> provider) {
        return proxyProvideNavigationViewModel(facilityUIModule, provider.get());
    }

    public static ViewModel proxyProvideNavigationViewModel(FacilityUIModule facilityUIModule, NavigationViewModel navigationViewModel) {
        return (ViewModel) Preconditions.checkNotNull(facilityUIModule.provideNavigationViewModel(navigationViewModel), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public ViewModel get() {
        return provideInstance(this.module, this.modelProvider);
    }
}
