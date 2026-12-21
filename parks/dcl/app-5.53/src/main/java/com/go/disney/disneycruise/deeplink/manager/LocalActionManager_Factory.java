package com.go.disney.disneycruise.deeplink.manager;

import dagger.internal.Factory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class LocalActionManager_Factory implements Factory<LocalActionManager> {
    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LocalActionManager m1051get() {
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
