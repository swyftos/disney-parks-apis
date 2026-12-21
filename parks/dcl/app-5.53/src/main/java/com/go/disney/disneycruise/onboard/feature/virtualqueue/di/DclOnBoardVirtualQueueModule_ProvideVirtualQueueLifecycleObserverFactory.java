package com.go.disney.disneycruise.onboard.feature.virtualqueue.di;

import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.VirtualQueueLifecycleObserver;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.repository.VirtualQueueRepository;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardVirtualQueueModule_ProvideVirtualQueueLifecycleObserverFactory implements Factory<VirtualQueueLifecycleObserver> {
    private final DclOnBoardVirtualQueueModule module;
    private final Provider<VirtualQueueRepository> virtualQueueRepositoryProvider;

    private DclOnBoardVirtualQueueModule_ProvideVirtualQueueLifecycleObserverFactory(DclOnBoardVirtualQueueModule module, Provider<VirtualQueueRepository> virtualQueueRepositoryProvider) {
        this.module = module;
        this.virtualQueueRepositoryProvider = virtualQueueRepositoryProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VirtualQueueLifecycleObserver m1493get() {
        return provideVirtualQueueLifecycleObserver(this.module, (VirtualQueueRepository) this.virtualQueueRepositoryProvider.get());
    }

    public static DclOnBoardVirtualQueueModule_ProvideVirtualQueueLifecycleObserverFactory create(DclOnBoardVirtualQueueModule module, Provider<VirtualQueueRepository> virtualQueueRepositoryProvider) {
        return new DclOnBoardVirtualQueueModule_ProvideVirtualQueueLifecycleObserverFactory(module, virtualQueueRepositoryProvider);
    }

    public static VirtualQueueLifecycleObserver provideVirtualQueueLifecycleObserver(DclOnBoardVirtualQueueModule instance, VirtualQueueRepository virtualQueueRepository) {
        return (VirtualQueueLifecycleObserver) Preconditions.checkNotNullFromProvides(instance.provideVirtualQueueLifecycleObserver(virtualQueueRepository));
    }
}
