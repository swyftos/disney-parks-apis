package com.disney.wdpro.dlr.fastpass_lib;

import com.disney.wdpro.commons.Time;
import com.disney.wdpro.dlr.fastpass_lib.common.model.DLRFastPassFeatureToggle;
import com.disney.wdpro.support.models.FastPassParks;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import java.util.List;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class DLRFastPassUIModule_ProvidesDLRFeatureToggleFactory implements Factory {
    private final Provider<List<FastPassParks>> fastPassParksProvider;
    private final DLRFastPassUIModule module;
    private final Provider<Time> timeProvider;

    public DLRFastPassUIModule_ProvidesDLRFeatureToggleFactory(DLRFastPassUIModule dLRFastPassUIModule, Provider<Time> provider, Provider<List<FastPassParks>> provider2) {
        this.module = dLRFastPassUIModule;
        this.timeProvider = provider;
        this.fastPassParksProvider = provider2;
    }

    public static DLRFastPassUIModule_ProvidesDLRFeatureToggleFactory create(DLRFastPassUIModule dLRFastPassUIModule, Provider<Time> provider, Provider<List<FastPassParks>> provider2) {
        return new DLRFastPassUIModule_ProvidesDLRFeatureToggleFactory(dLRFastPassUIModule, provider, provider2);
    }

    public static DLRFastPassFeatureToggle provideInstance(DLRFastPassUIModule dLRFastPassUIModule, Provider<Time> provider, Provider<List<FastPassParks>> provider2) {
        return proxyProvidesDLRFeatureToggle(dLRFastPassUIModule, provider.get(), provider2.get());
    }

    public static DLRFastPassFeatureToggle proxyProvidesDLRFeatureToggle(DLRFastPassUIModule dLRFastPassUIModule, Time time, List<FastPassParks> list) {
        return (DLRFastPassFeatureToggle) Preconditions.checkNotNull(dLRFastPassUIModule.providesDLRFeatureToggle(time, list), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public DLRFastPassFeatureToggle get() {
        return provideInstance(this.module, this.timeProvider, this.fastPassParksProvider);
    }
}
