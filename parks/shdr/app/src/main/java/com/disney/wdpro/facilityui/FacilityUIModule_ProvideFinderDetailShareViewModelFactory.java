package com.disney.wdpro.facilityui;

import android.content.Context;
import com.disney.wdpro.facilityui.viewmodels.FinderShareViewModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacilityUIModule_ProvideFinderDetailShareViewModelFactory implements Factory {
    private final Provider<Context> contextProvider;
    private final FacilityUIModule module;

    public FacilityUIModule_ProvideFinderDetailShareViewModelFactory(FacilityUIModule facilityUIModule, Provider<Context> provider) {
        this.module = facilityUIModule;
        this.contextProvider = provider;
    }

    public static FacilityUIModule_ProvideFinderDetailShareViewModelFactory create(FacilityUIModule facilityUIModule, Provider<Context> provider) {
        return new FacilityUIModule_ProvideFinderDetailShareViewModelFactory(facilityUIModule, provider);
    }

    public static FinderShareViewModel provideInstance(FacilityUIModule facilityUIModule, Provider<Context> provider) {
        return proxyProvideFinderDetailShareViewModel(facilityUIModule, provider.get());
    }

    public static FinderShareViewModel proxyProvideFinderDetailShareViewModel(FacilityUIModule facilityUIModule, Context context) {
        return (FinderShareViewModel) Preconditions.checkNotNull(facilityUIModule.provideFinderDetailShareViewModel(context), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public FinderShareViewModel get() {
        return provideInstance(this.module, this.contextProvider);
    }
}
