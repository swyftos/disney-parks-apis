package com.disney.cruise.disneycruise.feature.dmuster.di;

import com.disney.cruise.disneycruise.feature.dmuster.repositories.MusterDrillRepository;
import com.go.disney.disneycruise.onboard.data.muster.MusterDrillManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class MusterDrillModule_ProvideMusterDrillRepositoryFactory implements Factory<MusterDrillRepository> {
    private final MusterDrillModule module;
    private final Provider<MusterDrillManager> musterDrillManagerProvider;

    private MusterDrillModule_ProvideMusterDrillRepositoryFactory(MusterDrillModule module, Provider<MusterDrillManager> musterDrillManagerProvider) {
        this.module = module;
        this.musterDrillManagerProvider = musterDrillManagerProvider;
    }

    @Override // javax.inject.Provider
    public MusterDrillRepository get() {
        return provideMusterDrillRepository(this.module, this.musterDrillManagerProvider.get());
    }

    public static MusterDrillModule_ProvideMusterDrillRepositoryFactory create(MusterDrillModule module, Provider<MusterDrillManager> musterDrillManagerProvider) {
        return new MusterDrillModule_ProvideMusterDrillRepositoryFactory(module, musterDrillManagerProvider);
    }

    public static MusterDrillRepository provideMusterDrillRepository(MusterDrillModule instance, MusterDrillManager musterDrillManager) {
        return (MusterDrillRepository) Preconditions.checkNotNullFromProvides(instance.provideMusterDrillRepository(musterDrillManager));
    }
}
