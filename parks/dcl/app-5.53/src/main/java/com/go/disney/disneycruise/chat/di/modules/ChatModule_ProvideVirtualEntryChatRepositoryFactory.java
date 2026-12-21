package com.go.disney.disneycruise.chat.di.modules;

import com.go.disney.disneycruise.chat.data.repository.VirtualEntryChatRepository;
import com.go.disney.disneycruise.chat.data.repository.VirtualEntryChatRepositoryImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ChatModule_ProvideVirtualEntryChatRepositoryFactory implements Factory<VirtualEntryChatRepository> {
    private final ChatModule module;
    private final Provider<VirtualEntryChatRepositoryImpl> virtualEntryChatRepositoryImplProvider;

    private ChatModule_ProvideVirtualEntryChatRepositoryFactory(ChatModule module, Provider<VirtualEntryChatRepositoryImpl> virtualEntryChatRepositoryImplProvider) {
        this.module = module;
        this.virtualEntryChatRepositoryImplProvider = virtualEntryChatRepositoryImplProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VirtualEntryChatRepository m710get() {
        return provideVirtualEntryChatRepository(this.module, (VirtualEntryChatRepositoryImpl) this.virtualEntryChatRepositoryImplProvider.get());
    }

    public static ChatModule_ProvideVirtualEntryChatRepositoryFactory create(ChatModule module, Provider<VirtualEntryChatRepositoryImpl> virtualEntryChatRepositoryImplProvider) {
        return new ChatModule_ProvideVirtualEntryChatRepositoryFactory(module, virtualEntryChatRepositoryImplProvider);
    }

    public static VirtualEntryChatRepository provideVirtualEntryChatRepository(ChatModule instance, VirtualEntryChatRepositoryImpl virtualEntryChatRepositoryImpl) {
        return (VirtualEntryChatRepository) Preconditions.checkNotNullFromProvides(instance.provideVirtualEntryChatRepository(virtualEntryChatRepositoryImpl));
    }
}
