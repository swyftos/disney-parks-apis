package com.go.disney.disneycruise.deeplink.manager;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes5.dex */
public final class DeepLinkActionManager_Factory implements Factory<DeepLinkActionManager> {
    @Override // javax.inject.Provider
    public DeepLinkActionManager get() {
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
