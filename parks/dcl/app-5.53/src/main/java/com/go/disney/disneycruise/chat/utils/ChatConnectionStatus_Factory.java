package com.go.disney.disneycruise.chat.utils;

import dagger.internal.Factory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ChatConnectionStatus_Factory implements Factory<ChatConnectionStatus> {
    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ChatConnectionStatus m848get() {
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
