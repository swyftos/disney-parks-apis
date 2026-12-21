package com.go.disney.disneycruise.chat.di.modules;

import android.content.Context;
import android.content.res.Resources;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ChatModule_ProvideResourcesFactory implements Factory<Resources> {
    private final Provider<Context> contextProvider;
    private final ChatModule module;

    private ChatModule_ProvideResourcesFactory(ChatModule module, Provider<Context> contextProvider) {
        this.module = module;
        this.contextProvider = contextProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Resources m707get() {
        return provideResources(this.module, (Context) this.contextProvider.get());
    }

    public static ChatModule_ProvideResourcesFactory create(ChatModule module, Provider<Context> contextProvider) {
        return new ChatModule_ProvideResourcesFactory(module, contextProvider);
    }

    public static Resources provideResources(ChatModule instance, Context context) {
        return (Resources) Preconditions.checkNotNullFromProvides(instance.provideResources(context));
    }
}
