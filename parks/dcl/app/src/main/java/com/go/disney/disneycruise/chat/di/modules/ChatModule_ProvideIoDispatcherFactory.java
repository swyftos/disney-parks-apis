package com.go.disney.disneycruise.chat.di.modules;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes5.dex */
public final class ChatModule_ProvideIoDispatcherFactory implements Factory<CoroutineDispatcher> {
    private final ChatModule module;

    private ChatModule_ProvideIoDispatcherFactory(ChatModule module) {
        this.module = module;
    }

    @Override // javax.inject.Provider
    public CoroutineDispatcher get() {
        return provideIoDispatcher(this.module);
    }

    public static ChatModule_ProvideIoDispatcherFactory create(ChatModule module) {
        return new ChatModule_ProvideIoDispatcherFactory(module);
    }

    public static CoroutineDispatcher provideIoDispatcher(ChatModule instance) {
        return (CoroutineDispatcher) Preconditions.checkNotNullFromProvides(instance.provideIoDispatcher());
    }
}
