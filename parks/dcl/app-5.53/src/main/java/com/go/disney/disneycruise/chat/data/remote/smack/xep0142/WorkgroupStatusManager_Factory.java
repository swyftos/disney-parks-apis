package com.go.disney.disneycruise.chat.data.remote.smack.xep0142;

import dagger.internal.Factory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class WorkgroupStatusManager_Factory implements Factory<WorkgroupStatusManager> {
    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WorkgroupStatusManager m611get() {
        return newInstance();
    }

    public static WorkgroupStatusManager_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static WorkgroupStatusManager newInstance() {
        return new WorkgroupStatusManager();
    }

    private static final class InstanceHolder {
        static final WorkgroupStatusManager_Factory INSTANCE = new WorkgroupStatusManager_Factory();

        private InstanceHolder() {
        }
    }
}
