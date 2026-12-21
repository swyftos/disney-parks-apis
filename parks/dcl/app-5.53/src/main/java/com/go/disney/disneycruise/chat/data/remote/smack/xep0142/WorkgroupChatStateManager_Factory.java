package com.go.disney.disneycruise.chat.data.remote.smack.xep0142;

import dagger.internal.Factory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class WorkgroupChatStateManager_Factory implements Factory<WorkgroupChatStateManager> {
    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WorkgroupChatStateManager m608get() {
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
