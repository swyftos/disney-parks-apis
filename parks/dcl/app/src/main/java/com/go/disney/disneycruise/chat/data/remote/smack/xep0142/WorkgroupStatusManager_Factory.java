package com.go.disney.disneycruise.chat.data.remote.smack.xep0142;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes5.dex */
public final class WorkgroupStatusManager_Factory implements Factory<WorkgroupStatusManager> {
    @Override // javax.inject.Provider
    public WorkgroupStatusManager get() {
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
