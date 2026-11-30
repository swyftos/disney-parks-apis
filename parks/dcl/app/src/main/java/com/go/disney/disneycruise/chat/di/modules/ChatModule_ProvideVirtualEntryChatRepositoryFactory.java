package com.go.disney.disneycruise.chat.di.modules;

import com.go.disney.disneycruise.chat.data.repository.VirtualEntryChatRepository;
import com.go.disney.disneycruise.chat.data.repository.VirtualEntryChatRepositoryImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ChatModule_ProvideVirtualEntryChatRepositoryFactory implements Factory<VirtualEntryChatRepository> {
    private final ChatModule module;
    private final Provider<VirtualEntryChatRepositoryImpl> virtualEntryChatRepositoryImplProvider;

    private ChatModule_ProvideVirtualEntryChatRepositoryFactory(ChatModule module, Provider<VirtualEntryChatRepositoryImpl> virtualEntryChatRepositoryImplProvider) {
        this.module = module;
        this.virtualEntryChatRepositoryImplProvider = virtualEntryChatRepositoryImplProvider;
    }

    @Override // javax.inject.Provider
    public VirtualEntryChatRepository get() {
        return provideVirtualEntryChatRepository(this.module, this.virtualEntryChatRepositoryImplProvider.get());
    }

    public static ChatModule_ProvideVirtualEntryChatRepositoryFactory create(ChatModule module, Provider<VirtualEntryChatRepositoryImpl> virtualEntryChatRepositoryImplProvider) {
        return new ChatModule_ProvideVirtualEntryChatRepositoryFactory(module, virtualEntryChatRepositoryImplProvider);
    }

    public static VirtualEntryChatRepository provideVirtualEntryChatRepository(ChatModule instance, VirtualEntryChatRepositoryImpl virtualEntryChatRepositoryImpl) {
        return (VirtualEntryChatRepository) Preconditions.checkNotNullFromProvides(instance.provideVirtualEntryChatRepository(virtualEntryChatRepositoryImpl));
    }
}
