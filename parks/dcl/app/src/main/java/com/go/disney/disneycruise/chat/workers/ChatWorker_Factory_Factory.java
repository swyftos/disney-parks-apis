package com.go.disney.disneycruise.chat.workers;

import com.go.disney.disneycruise.chat.data.remote.smack.ChatSyncManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ChatWorker_Factory_Factory implements Factory<ChatWorker.Factory> {
    private final Provider<ChatSyncManager> chatSyncManagerProvider;

    private ChatWorker_Factory_Factory(Provider<ChatSyncManager> chatSyncManagerProvider) {
        this.chatSyncManagerProvider = chatSyncManagerProvider;
    }

    @Override // javax.inject.Provider
    public ChatWorker.Factory get() {
        return newInstance(this.chatSyncManagerProvider.get());
    }

    public static ChatWorker_Factory_Factory create(Provider<ChatSyncManager> chatSyncManagerProvider) {
        return new ChatWorker_Factory_Factory(chatSyncManagerProvider);
    }

    public static ChatWorker.Factory newInstance(ChatSyncManager chatSyncManager) {
        return new ChatWorker.Factory(chatSyncManager);
    }
}
