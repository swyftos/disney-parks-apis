package com.go.disney.disneycruise.onboard.feature.virtualqueue.data.jobscheduler;

import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.VirtualQueueLifecycleObserver;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.repository.VirtualQueueRepository;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class VirtualQueueJobService_MembersInjector implements MembersInjector<VirtualQueueJobService> {
    private final Provider<VirtualQueueLifecycleObserver> lifecycleObserverProvider;
    private final Provider<VirtualQueueRepository> repositoryProvider;

    private VirtualQueueJobService_MembersInjector(Provider<VirtualQueueRepository> repositoryProvider, Provider<VirtualQueueLifecycleObserver> lifecycleObserverProvider) {
        this.repositoryProvider = repositoryProvider;
        this.lifecycleObserverProvider = lifecycleObserverProvider;
    }

    public void injectMembers(VirtualQueueJobService instance) {
        injectRepository(instance, (VirtualQueueRepository) this.repositoryProvider.get());
        injectLifecycleObserver(instance, (VirtualQueueLifecycleObserver) this.lifecycleObserverProvider.get());
    }

    public static MembersInjector<VirtualQueueJobService> create(Provider<VirtualQueueRepository> repositoryProvider, Provider<VirtualQueueLifecycleObserver> lifecycleObserverProvider) {
        return new VirtualQueueJobService_MembersInjector(repositoryProvider, lifecycleObserverProvider);
    }

    public static void injectRepository(VirtualQueueJobService instance, VirtualQueueRepository repository) {
        instance.repository = repository;
    }

    public static void injectLifecycleObserver(VirtualQueueJobService instance, VirtualQueueLifecycleObserver lifecycleObserver) {
        instance.lifecycleObserver = lifecycleObserver;
    }
}
