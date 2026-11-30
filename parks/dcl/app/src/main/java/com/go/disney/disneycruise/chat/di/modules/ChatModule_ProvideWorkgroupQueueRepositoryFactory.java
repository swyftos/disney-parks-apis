package com.go.disney.disneycruise.chat.di.modules;

import com.go.disney.disneycruise.chat.data.repository.WorkgroupQueueRepository;
import com.go.disney.disneycruise.chat.data.repository.WorkgroupQueueRepositoryImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ChatModule_ProvideWorkgroupQueueRepositoryFactory implements Factory<WorkgroupQueueRepository> {
    private final ChatModule module;
    private final Provider<WorkgroupQueueRepositoryImpl> workgroupQueueRepositoryImplProvider;

    private ChatModule_ProvideWorkgroupQueueRepositoryFactory(ChatModule module, Provider<WorkgroupQueueRepositoryImpl> workgroupQueueRepositoryImplProvider) {
        this.module = module;
        this.workgroupQueueRepositoryImplProvider = workgroupQueueRepositoryImplProvider;
    }

    @Override // javax.inject.Provider
    public WorkgroupQueueRepository get() {
        return provideWorkgroupQueueRepository(this.module, this.workgroupQueueRepositoryImplProvider.get());
    }

    public static ChatModule_ProvideWorkgroupQueueRepositoryFactory create(ChatModule module, Provider<WorkgroupQueueRepositoryImpl> workgroupQueueRepositoryImplProvider) {
        return new ChatModule_ProvideWorkgroupQueueRepositoryFactory(module, workgroupQueueRepositoryImplProvider);
    }

    public static WorkgroupQueueRepository provideWorkgroupQueueRepository(ChatModule instance, WorkgroupQueueRepositoryImpl workgroupQueueRepositoryImpl) {
        return (WorkgroupQueueRepository) Preconditions.checkNotNullFromProvides(instance.provideWorkgroupQueueRepository(workgroupQueueRepositoryImpl));
    }
}
