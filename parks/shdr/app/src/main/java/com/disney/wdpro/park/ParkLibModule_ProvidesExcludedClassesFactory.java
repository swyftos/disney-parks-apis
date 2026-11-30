package com.disney.wdpro.park;

import com.disney.wdpro.commons.BaseActivity;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ParkLibModule_ProvidesExcludedClassesFactory implements Factory {
    private final ParkLibModule module;

    public ParkLibModule_ProvidesExcludedClassesFactory(ParkLibModule parkLibModule) {
        this.module = parkLibModule;
    }

    public static ParkLibModule_ProvidesExcludedClassesFactory create(ParkLibModule parkLibModule) {
        return new ParkLibModule_ProvidesExcludedClassesFactory(parkLibModule);
    }

    public static Set<Class<? extends BaseActivity>> provideInstance(ParkLibModule parkLibModule) {
        return proxyProvidesExcludedClasses(parkLibModule);
    }

    public static Set<Class<? extends BaseActivity>> proxyProvidesExcludedClasses(ParkLibModule parkLibModule) {
        return (Set) Preconditions.checkNotNull(parkLibModule.providesExcludedClasses(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public Set<Class<? extends BaseActivity>> get() {
        return provideInstance(this.module);
    }
}
