package com.go.disney.disneycruise.chat.data.repository;

import com.go.disney.disneycruise.chat.data.repository.Sources.ChatConversationLocalDataSource;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ChatConversationRepository_Factory implements Factory<ChatConversationRepository> {
    private final Provider<ChatConversationLocalDataSource> chatConversationLocalDataSourceProvider;

    private ChatConversationRepository_Factory(Provider<ChatConversationLocalDataSource> chatConversationLocalDataSourceProvider) {
        this.chatConversationLocalDataSourceProvider = chatConversationLocalDataSourceProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ChatConversationRepository m617get() {
        return newInstance((ChatConversationLocalDataSource) this.chatConversationLocalDataSourceProvider.get());
    }

    public static ChatConversationRepository_Factory create(Provider<ChatConversationLocalDataSource> chatConversationLocalDataSourceProvider) {
        return new ChatConversationRepository_Factory(chatConversationLocalDataSourceProvider);
    }

    public static ChatConversationRepository newInstance(ChatConversationLocalDataSource chatConversationLocalDataSource) {
        return new ChatConversationRepository(chatConversationLocalDataSource);
    }
}
