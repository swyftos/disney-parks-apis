package com.go.disney.disneycruise.chat.di.modules;

import android.content.Context;
import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ChatModule_ProvideSharedPreferencesFactory implements Factory<SharedPreferences> {
    private final Provider<Context> contextProvider;
    private final ChatModule module;

    private ChatModule_ProvideSharedPreferencesFactory(ChatModule module, Provider<Context> contextProvider) {
        this.module = module;
        this.contextProvider = contextProvider;
    }

    @Override // javax.inject.Provider
    public SharedPreferences get() {
        return provideSharedPreferences(this.module, this.contextProvider.get());
    }

    public static ChatModule_ProvideSharedPreferencesFactory create(ChatModule module, Provider<Context> contextProvider) {
        return new ChatModule_ProvideSharedPreferencesFactory(module, contextProvider);
    }

    public static SharedPreferences provideSharedPreferences(ChatModule instance, Context context) {
        return (SharedPreferences) Preconditions.checkNotNullFromProvides(instance.provideSharedPreferences(context));
    }
}
