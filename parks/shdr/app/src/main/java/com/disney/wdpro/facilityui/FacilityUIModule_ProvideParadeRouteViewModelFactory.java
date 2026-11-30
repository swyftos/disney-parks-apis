package com.disney.wdpro.facilityui;

import androidx.lifecycle.ViewModel;
import com.disney.wdpro.facilityui.viewmodels.ParadeRouteViewModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityUIModule_ProvideParadeRouteViewModelFactory implements Factory {
    private final Provider<ParadeRouteViewModel> modelProvider;
    private final FacilityUIModule module;

    public FacilityUIModule_ProvideParadeRouteViewModelFactory(FacilityUIModule facilityUIModule, Provider<ParadeRouteViewModel> provider) {
        this.module = facilityUIModule;
        this.modelProvider = provider;
    }

    public static FacilityUIModule_ProvideParadeRouteViewModelFactory create(FacilityUIModule facilityUIModule, Provider<ParadeRouteViewModel> provider) {
        return new FacilityUIModule_ProvideParadeRouteViewModelFactory(facilityUIModule, provider);
    }

    public static ViewModel provideInstance(FacilityUIModule facilityUIModule, Provider<ParadeRouteViewModel> provider) {
        return proxyProvideParadeRouteViewModel(facilityUIModule, provider.get());
    }

    public static ViewModel proxyProvideParadeRouteViewModel(FacilityUIModule facilityUIModule, ParadeRouteViewModel paradeRouteViewModel) {
        return (ViewModel) Preconditions.checkNotNull(facilityUIModule.provideParadeRouteViewModel(paradeRouteViewModel), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public ViewModel get() {
        return provideInstance(this.module, this.modelProvider);
    }
}
