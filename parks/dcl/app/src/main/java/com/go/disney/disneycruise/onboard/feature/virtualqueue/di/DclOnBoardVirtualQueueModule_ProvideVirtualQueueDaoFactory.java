package com.go.disney.disneycruise.onboard.feature.virtualqueue.di;

import com.go.disney.disneycruise.onboard.data.local.OnboardDatabase;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.local.VirtualQueueDao;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardVirtualQueueModule_ProvideVirtualQueueDaoFactory implements Factory<VirtualQueueDao> {
    private final DclOnBoardVirtualQueueModule module;
    private final Provider<OnboardDatabase> onboardDatabaseProvider;

    private DclOnBoardVirtualQueueModule_ProvideVirtualQueueDaoFactory(DclOnBoardVirtualQueueModule module, Provider<OnboardDatabase> onboardDatabaseProvider) {
        this.module = module;
        this.onboardDatabaseProvider = onboardDatabaseProvider;
    }

    @Override // javax.inject.Provider
    public VirtualQueueDao get() {
        return provideVirtualQueueDao(this.module, this.onboardDatabaseProvider.get());
    }

    public static DclOnBoardVirtualQueueModule_ProvideVirtualQueueDaoFactory create(DclOnBoardVirtualQueueModule module, Provider<OnboardDatabase> onboardDatabaseProvider) {
        return new DclOnBoardVirtualQueueModule_ProvideVirtualQueueDaoFactory(module, onboardDatabaseProvider);
    }

    public static VirtualQueueDao provideVirtualQueueDao(DclOnBoardVirtualQueueModule instance, OnboardDatabase onboardDatabase) {
        return (VirtualQueueDao) Preconditions.checkNotNullFromProvides(instance.provideVirtualQueueDao(onboardDatabase));
    }
}
