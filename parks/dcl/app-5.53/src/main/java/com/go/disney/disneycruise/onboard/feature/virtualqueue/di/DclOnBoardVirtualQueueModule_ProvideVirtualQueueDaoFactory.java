package com.go.disney.disneycruise.onboard.feature.virtualqueue.di;

import com.go.disney.disneycruise.onboard.data.local.OnboardDatabase;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.local.VirtualQueueDao;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardVirtualQueueModule_ProvideVirtualQueueDaoFactory implements Factory<VirtualQueueDao> {
    private final DclOnBoardVirtualQueueModule module;
    private final Provider<OnboardDatabase> onboardDatabaseProvider;

    private DclOnBoardVirtualQueueModule_ProvideVirtualQueueDaoFactory(DclOnBoardVirtualQueueModule module, Provider<OnboardDatabase> onboardDatabaseProvider) {
        this.module = module;
        this.onboardDatabaseProvider = onboardDatabaseProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VirtualQueueDao m1492get() {
        return provideVirtualQueueDao(this.module, (OnboardDatabase) this.onboardDatabaseProvider.get());
    }

    public static DclOnBoardVirtualQueueModule_ProvideVirtualQueueDaoFactory create(DclOnBoardVirtualQueueModule module, Provider<OnboardDatabase> onboardDatabaseProvider) {
        return new DclOnBoardVirtualQueueModule_ProvideVirtualQueueDaoFactory(module, onboardDatabaseProvider);
    }

    public static VirtualQueueDao provideVirtualQueueDao(DclOnBoardVirtualQueueModule instance, OnboardDatabase onboardDatabase) {
        return (VirtualQueueDao) Preconditions.checkNotNullFromProvides(instance.provideVirtualQueueDao(onboardDatabase));
    }
}
