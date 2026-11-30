package com.go.disney.disneycruise.chat.data.remote.smack.xep0142;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes5.dex */
public final class WorkgroupChatStateManager_Factory implements Factory<WorkgroupChatStateManager> {
    @Override // javax.inject.Provider
    public WorkgroupChatStateManager get() {
        return newInstance();
    }

    public static WorkgroupChatStateManager_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static WorkgroupChatStateManager newInstance() {
        return new WorkgroupChatStateManager();
    }

    private static final class InstanceHolder {
        static final WorkgroupChatStateManager_Factory INSTANCE = new WorkgroupChatStateManager_Factory();

        private InstanceHolder() {
        }
    }
}
