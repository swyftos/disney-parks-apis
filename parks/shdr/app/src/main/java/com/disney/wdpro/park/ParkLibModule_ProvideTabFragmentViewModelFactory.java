package com.disney.wdpro.park;

import androidx.lifecycle.ViewModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ParkLibModule_ProvideTabFragmentViewModelFactory implements Factory {
    private final ParkLibModule module;

    public ParkLibModule_ProvideTabFragmentViewModelFactory(ParkLibModule parkLibModule) {
        this.module = parkLibModule;
    }

    public static ParkLibModule_ProvideTabFragmentViewModelFactory create(ParkLibModule parkLibModule) {
        return new ParkLibModule_ProvideTabFragmentViewModelFactory(parkLibModule);
    }

    public static ViewModel provideInstance(ParkLibModule parkLibModule) {
        return proxyProvideTabFragmentViewModel(parkLibModule);
    }

    public static ViewModel proxyProvideTabFragmentViewModel(ParkLibModule parkLibModule) {
        return (ViewModel) Preconditions.checkNotNull(parkLibModule.provideTabFragmentViewModel(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public ViewModel get() {
        return provideInstance(this.module);
    }
}
