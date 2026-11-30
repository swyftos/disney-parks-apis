package com.go.disney.disneycruise.chat.di.modules;

import android.content.Context;
import com.go.disney.disneycruise.chat.data.database.ChatDatabase;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ChatModule_ProvideChatDatabaseFactory implements Factory<ChatDatabase> {
    private final Provider<Context> contextProvider;
    private final ChatModule module;

    private ChatModule_ProvideChatDatabaseFactory(ChatModule module, Provider<Context> contextProvider) {
        this.module = module;
        this.contextProvider = contextProvider;
    }

    @Override // javax.inject.Provider
    public ChatDatabase get() {
        return provideChatDatabase(this.module, this.contextProvider.get());
    }

    public static ChatModule_ProvideChatDatabaseFactory create(ChatModule module, Provider<Context> contextProvider) {
        return new ChatModule_ProvideChatDatabaseFactory(module, contextProvider);
    }

    public static ChatDatabase provideChatDatabase(ChatModule instance, Context context) {
        return (ChatDatabase) Preconditions.checkNotNullFromProvides(instance.provideChatDatabase(context));
    }
}
