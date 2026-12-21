package com.go.disney.disneycruise.chat.data.repository;

import com.go.disney.disneycruise.chat.data.remote.megalodon.ChatClient;
import com.go.disney.disneycruise.chat.data.repository.Sources.ChatMessageLocalDataSource;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ChatMessageRepository_Factory implements Factory<ChatMessageRepository> {
    private final Provider<ChatClient> chatClientProvider;
    private final Provider<ChatMessageLocalDataSource> chatMessageLocalDataSourceProvider;

    private ChatMessageRepository_Factory(Provider<ChatMessageLocalDataSource> chatMessageLocalDataSourceProvider, Provider<ChatClient> chatClientProvider) {
        this.chatMessageLocalDataSourceProvider = chatMessageLocalDataSourceProvider;
        this.chatClientProvider = chatClientProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ChatMessageRepository m623get() {
        return newInstance((ChatMessageLocalDataSource) this.chatMessageLocalDataSourceProvider.get(), (ChatClient) this.chatClientProvider.get());
    }

    public static ChatMessageRepository_Factory create(Provider<ChatMessageLocalDataSource> chatMessageLocalDataSourceProvider, Provider<ChatClient> chatClientProvider) {
        return new ChatMessageRepository_Factory(chatMessageLocalDataSourceProvider, chatClientProvider);
    }

    public static ChatMessageRepository newInstance(ChatMessageLocalDataSource chatMessageLocalDataSource, ChatClient chatClient) {
        return new ChatMessageRepository(chatMessageLocalDataSource, chatClient);
    }
}
