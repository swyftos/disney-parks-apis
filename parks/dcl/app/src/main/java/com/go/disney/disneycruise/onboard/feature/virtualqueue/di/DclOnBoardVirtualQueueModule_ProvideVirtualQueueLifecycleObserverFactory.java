package com.go.disney.disneycruise.onboard.feature.virtualqueue.di;

import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.VirtualQueueLifecycleObserver;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.repository.VirtualQueueRepository;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardVirtualQueueModule_ProvideVirtualQueueLifecycleObserverFactory implements Factory<VirtualQueueLifecycleObserver> {
    private final DclOnBoardVirtualQueueModule module;
    private final Provider<VirtualQueueRepository> virtualQueueRepositoryProvider;

    private DclOnBoardVirtualQueueModule_ProvideVirtualQueueLifecycleObserverFactory(DclOnBoardVirtualQueueModule module, Provider<VirtualQueueRepository> virtualQueueRepositoryProvider) {
        this.module = module;
        this.virtualQueueRepositoryProvider = virtualQueueRepositoryProvider;
    }

    @Override // javax.inject.Provider
    public VirtualQueueLifecycleObserver get() {
        return provideVirtualQueueLifecycleObserver(this.module, this.virtualQueueRepositoryProvider.get());
    }

    public static DclOnBoardVirtualQueueModule_ProvideVirtualQueueLifecycleObserverFactory create(DclOnBoardVirtualQueueModule module, Provider<VirtualQueueRepository> virtualQueueRepositoryProvider) {
        return new DclOnBoardVirtualQueueModule_ProvideVirtualQueueLifecycleObserverFactory(module, virtualQueueRepositoryProvider);
    }

    public static VirtualQueueLifecycleObserver provideVirtualQueueLifecycleObserver(DclOnBoardVirtualQueueModule instance, VirtualQueueRepository virtualQueueRepository) {
        return (VirtualQueueLifecycleObserver) Preconditions.checkNotNullFromProvides(instance.provideVirtualQueueLifecycleObserver(virtualQueueRepository));
    }
}
