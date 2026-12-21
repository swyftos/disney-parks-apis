package com.go.disney.disneycruise.deeplink.manager;

import dagger.internal.Factory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DeepLinkActionManager_Factory implements Factory<DeepLinkActionManager> {
    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DeepLinkActionManager m1049get() {
        return newInstance();
    }

    public static DeepLinkActionManager_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DeepLinkActionManager newInstance() {
        return new DeepLinkActionManager();
    }

    private static final class InstanceHolder {
        static final DeepLinkActionManager_Factory INSTANCE = new DeepLinkActionManager_Factory();

        private InstanceHolder() {
        }
    }
}
