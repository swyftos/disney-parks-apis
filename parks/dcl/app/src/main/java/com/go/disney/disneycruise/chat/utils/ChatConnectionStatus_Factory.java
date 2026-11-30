package com.go.disney.disneycruise.chat.utils;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes5.dex */
public final class ChatConnectionStatus_Factory implements Factory<ChatConnectionStatus> {
    @Override // javax.inject.Provider
    public ChatConnectionStatus get() {
        return newInstance();
    }

    public static ChatConnectionStatus_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ChatConnectionStatus newInstance() {
        return new ChatConnectionStatus();
    }

    private static final class InstanceHolder {
        static final ChatConnectionStatus_Factory INSTANCE = new ChatConnectionStatus_Factory();

        private InstanceHolder() {
        }
    }
}
