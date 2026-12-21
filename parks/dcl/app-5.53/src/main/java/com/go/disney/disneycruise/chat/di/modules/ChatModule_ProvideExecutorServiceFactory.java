package com.go.disney.disneycruise.chat.di.modules;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ChatModule_ProvideExecutorServiceFactory implements Factory<ExecutorService> {
    private final ChatModule module;

    private ChatModule_ProvideExecutorServiceFactory(ChatModule module) {
        this.module = module;
    }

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
