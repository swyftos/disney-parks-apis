package com.go.disney.disneycruise.chat.data.repository;

import com.go.disney.disneycruise.chat.data.remote.megalodon.ChatClient;
import com.go.disney.disneycruise.chat.data.repository.Sources.ChatMessageLocalDataSource;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ChatMessageRepository_Factory implements Factory<ChatMessageRepository> {
    private final Provider<ChatClient> chatClientProvider;
    private final Provider<ChatMessageLocalDataSource> chatMessageLocalDataSourceProvider;

    private ChatMessageRepository_Factory(Provider<ChatMessageLocalDataSource> chatMessageLocalDataSourceProvider, Provider<ChatClient> chatClientProvider) {
        this.chatMessageLocalDataSourceProvider = chatMessageLocalDataSourceProvider;
        this.chatClientProvider = chatClientProvider;
    }

    @Override // javax.inject.Provider
    public ChatMessageRepository get() {
        return newInstance(this.chatMessageLocalDataSourceProvider.get(), this.chatClientProvider.get());
    }

    public static ChatMessageRepository_Factory create(Provider<ChatMessageLocalDataSource> chatMessageLocalDataSourceProvider, Provider<ChatClient> chatClientProvider) {
        return new ChatMessageRepository_Factory(chatMessageLocalDataSourceProvider, chatClientProvider);
    }

    public static ChatMessageRepository newInstance(ChatMessageLocalDataSource chatMessageLocalDataSource, ChatClient chatClient) {
        return new ChatMessageRepository(chatMessageLocalDataSource, chatClient);
    }
}
