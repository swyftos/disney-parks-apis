package com.go.disney.disneycruise.chat.workers;

import com.go.disney.disneycruise.chat.data.remote.smack.ChatSyncManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ChatWorker_Factory_Factory implements Factory<ChatWorker.Factory> {
    private final Provider<ChatSyncManager> chatSyncManagerProvider;

    private ChatWorker_Factory_Factory(Provider<ChatSyncManager> chatSyncManagerProvider) {
        this.chatSyncManagerProvider = chatSyncManagerProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ChatWorker.Factory m849get() {
        return newInstance((ChatSyncManager) this.chatSyncManagerProvider.get());
    }

    public static ChatWorker_Factory_Factory create(Provider<ChatSyncManager> chatSyncManagerProvider) {
        return new ChatWorker_Factory_Factory(chatSyncManagerProvider);
    }

    public static ChatWorker.Factory newInstance(ChatSyncManager chatSyncManager) {
        return new ChatWorker.Factory(chatSyncManager);
    }
}
