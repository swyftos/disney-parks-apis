package com.go.disney.disneycruise.chat.di.modules;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes5.dex */
public final class ChatModule_ProvideExecutorServiceFactory implements Factory<ExecutorService> {
    private final ChatModule module;

    private ChatModule_ProvideExecutorServiceFactory(ChatModule module) {
        this.module = module;
    }

    @Override // javax.inject.Provider
    public ExecutorService get() {
        return provideExecutorService(this.module);
    }

    public static ChatModule_ProvideExecutorServiceFactory create(ChatModule module) {
        return new ChatModule_ProvideExecutorServiceFactory(module);
    }

    public static ExecutorService provideExecutorService(ChatModule instance) {
        return (ExecutorService) Preconditions.checkNotNullFromProvides(instance.provideExecutorService());
    }
}
