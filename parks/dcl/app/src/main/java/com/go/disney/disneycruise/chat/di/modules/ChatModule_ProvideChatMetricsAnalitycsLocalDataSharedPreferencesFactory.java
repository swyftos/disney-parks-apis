package com.go.disney.disneycruise.chat.di.modules;

import android.content.Context;
import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ChatModule_ProvideChatMetricsAnalitycsLocalDataSharedPreferencesFactory implements Factory<SharedPreferences> {
    private final Provider<Context> contextProvider;
    private final ChatModule module;

    private ChatModule_ProvideChatMetricsAnalitycsLocalDataSharedPreferencesFactory(ChatModule module, Provider<Context> contextProvider) {
        this.module = module;
        this.contextProvider = contextProvider;
    }

    @Override // javax.inject.Provider
    public SharedPreferences get() {
        return provideChatMetricsAnalitycsLocalDataSharedPreferences(this.module, this.contextProvider.get());
    }

    public static ChatModule_ProvideChatMetricsAnalitycsLocalDataSharedPreferencesFactory create(ChatModule module, Provider<Context> contextProvider) {
        return new ChatModule_ProvideChatMetricsAnalitycsLocalDataSharedPreferencesFactory(module, contextProvider);
    }

    public static SharedPreferences provideChatMetricsAnalitycsLocalDataSharedPreferences(ChatModule instance, Context context) {
        return (SharedPreferences) Preconditions.checkNotNullFromProvides(instance.provideChatMetricsAnalitycsLocalDataSharedPreferences(context));
    }
}
