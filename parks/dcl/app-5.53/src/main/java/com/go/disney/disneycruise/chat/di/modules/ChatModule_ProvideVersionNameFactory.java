package com.go.disney.disneycruise.chat.di.modules;

import android.content.Context;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ChatModule_ProvideVersionNameFactory implements Factory<String> {
    private final Provider<Context> contextProvider;
    private final ChatModule module;

    private ChatModule_ProvideVersionNameFactory(ChatModule module, Provider<Context> contextProvider) {
        this.module = module;
        this.contextProvider = contextProvider;
    }

    public String get() {
        return provideVersionName(this.module, (Context) this.contextProvider.get());
    }

    public static ChatModule_ProvideVersionNameFactory create(ChatModule module, Provider<Context> contextProvider) {
        return new ChatModule_ProvideVersionNameFactory(module, contextProvider);
    }

    public static String provideVersionName(ChatModule instance, Context context) {
        return (String) Preconditions.checkNotNullFromProvides(instance.provideVersionName(context));
    }
}
