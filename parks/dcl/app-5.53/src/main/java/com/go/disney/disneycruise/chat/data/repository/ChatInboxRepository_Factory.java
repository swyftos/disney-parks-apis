package com.go.disney.disneycruise.chat.data.repository;

import com.go.disney.disneycruise.chat.data.repository.Sources.ChatInboxLocalDataSource;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ChatInboxRepository_Factory implements Factory<ChatInboxRepository> {
    private final Provider<ChatInboxLocalDataSource> chatInboxLocalDataSourceProvider;

    private ChatInboxRepository_Factory(Provider<ChatInboxLocalDataSource> chatInboxLocalDataSourceProvider) {
        this.chatInboxLocalDataSourceProvider = chatInboxLocalDataSourceProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ChatInboxRepository m618get() {
        return newInstance((ChatInboxLocalDataSource) this.chatInboxLocalDataSourceProvider.get());
    }

    public static ChatInboxRepository_Factory create(Provider<ChatInboxLocalDataSource> chatInboxLocalDataSourceProvider) {
        return new ChatInboxRepository_Factory(chatInboxLocalDataSourceProvider);
    }

    public static ChatInboxRepository newInstance(ChatInboxLocalDataSource chatInboxLocalDataSource) {
        return new ChatInboxRepository(chatInboxLocalDataSource);
    }
}
