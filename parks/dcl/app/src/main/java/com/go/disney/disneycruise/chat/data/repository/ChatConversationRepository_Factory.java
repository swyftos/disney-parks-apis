package com.go.disney.disneycruise.chat.data.repository;

import com.go.disney.disneycruise.chat.data.repository.Sources.ChatConversationLocalDataSource;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ChatConversationRepository_Factory implements Factory<ChatConversationRepository> {
    private final Provider<ChatConversationLocalDataSource> chatConversationLocalDataSourceProvider;

    private ChatConversationRepository_Factory(Provider<ChatConversationLocalDataSource> chatConversationLocalDataSourceProvider) {
        this.chatConversationLocalDataSourceProvider = chatConversationLocalDataSourceProvider;
    }

    @Override // javax.inject.Provider
    public ChatConversationRepository get() {
        return newInstance(this.chatConversationLocalDataSourceProvider.get());
    }

    public static ChatConversationRepository_Factory create(Provider<ChatConversationLocalDataSource> chatConversationLocalDataSourceProvider) {
        return new ChatConversationRepository_Factory(chatConversationLocalDataSourceProvider);
    }

    public static ChatConversationRepository newInstance(ChatConversationLocalDataSource chatConversationLocalDataSource) {
        return new ChatConversationRepository(chatConversationLocalDataSource);
    }
}
