package com.go.disney.disneycruise.deeplink.manager;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes5.dex */
public final class LocalActionManager_Factory implements Factory<LocalActionManager> {
    @Override // javax.inject.Provider
    public LocalActionManager get() {
        return newInstance();
    }

    public static LocalActionManager_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static LocalActionManager newInstance() {
        return new LocalActionManager();
    }

    private static final class InstanceHolder {
        static final LocalActionManager_Factory INSTANCE = new LocalActionManager_Factory();

        private InstanceHolder() {
        }
    }
}
