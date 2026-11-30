package com.go.disney.disneycruise.chat.data.repository;

import com.go.disney.disneycruise.chat.data.repository.Sources.ChatInboxLocalDataSource;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ChatInboxRepository_Factory implements Factory<ChatInboxRepository> {
    private final Provider<ChatInboxLocalDataSource> chatInboxLocalDataSourceProvider;

    private ChatInboxRepository_Factory(Provider<ChatInboxLocalDataSource> chatInboxLocalDataSourceProvider) {
        this.chatInboxLocalDataSourceProvider = chatInboxLocalDataSourceProvider;
    }

    @Override // javax.inject.Provider
    public ChatInboxRepository get() {
        return newInstance(this.chatInboxLocalDataSourceProvider.get());
    }

    public static ChatInboxRepository_Factory create(Provider<ChatInboxLocalDataSource> chatInboxLocalDataSourceProvider) {
        return new ChatInboxRepository_Factory(chatInboxLocalDataSourceProvider);
    }

    public static ChatInboxRepository newInstance(ChatInboxLocalDataSource chatInboxLocalDataSource) {
        return new ChatInboxRepository(chatInboxLocalDataSource);
    }
}
