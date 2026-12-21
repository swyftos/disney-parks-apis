package com.go.disney.disneycruise.chat.di.modules;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ChatModule_ProvideIoDispatcherFactory implements Factory<CoroutineDispatcher> {
    private final ChatModule module;

    private ChatModule_ProvideIoDispatcherFactory(ChatModule module) {
        this.module = module;
    }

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
