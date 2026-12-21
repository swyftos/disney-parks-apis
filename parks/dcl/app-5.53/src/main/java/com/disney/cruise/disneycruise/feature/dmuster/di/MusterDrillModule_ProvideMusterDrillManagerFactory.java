package com.disney.cruise.disneycruise.feature.dmuster.di;

import com.go.disney.disneycruise.onboard.data.muster.MusterDrillManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class MusterDrillModule_ProvideMusterDrillManagerFactory implements Factory<MusterDrillManager> {
    private final MusterDrillModule module;

    private MusterDrillModule_ProvideMusterDrillManagerFactory(MusterDrillModule module) {
        this.module = module;
    }

    @Override // javax.inject.Provider
    public MusterDrillManager get() {
        return provideMusterDrillManager(this.module);
    }

    public static MusterDrillModule_ProvideMusterDrillManagerFactory create(MusterDrillModule module) {
        return new MusterDrillModule_ProvideMusterDrillManagerFactory(module);
    }

    public static MusterDrillManager provideMusterDrillManager(MusterDrillModule instance) {
        return (MusterDrillManager) Preconditions.checkNotNullFromProvides(instance.getMusterDrillManager());
    }
}
