package com.go.disney.disneycruise.chat.di.modules;

import android.content.Context;
import android.content.res.Resources;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ChatModule_ProvideResourcesFactory implements Factory<Resources> {
    private final Provider<Context> contextProvider;
    private final ChatModule module;

    private ChatModule_ProvideResourcesFactory(ChatModule module, Provider<Context> contextProvider) {
        this.module = module;
        this.contextProvider = contextProvider;
    }

    @Override // javax.inject.Provider
    public Resources get() {
        return provideResources(this.module, this.contextProvider.get());
    }

    public static ChatModule_ProvideResourcesFactory create(ChatModule module, Provider<Context> contextProvider) {
        return new ChatModule_ProvideResourcesFactory(module, contextProvider);
    }

    public static Resources provideResources(ChatModule instance, Context context) {
        return (Resources) Preconditions.checkNotNullFromProvides(instance.provideResources(context));
    }
}
