package com.go.disney.disneycruise.notification;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes5.dex */
public final class AdobeNotificationHelper_Factory implements Factory<AdobeNotificationHelper> {
    @Override // javax.inject.Provider
    public AdobeNotificationHelper get() {
        return newInstance();
    }

    public static AdobeNotificationHelper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AdobeNotificationHelper newInstance() {
        return new AdobeNotificationHelper();
    }

    private static final class InstanceHolder {
        static final AdobeNotificationHelper_Factory INSTANCE = new AdobeNotificationHelper_Factory();

        private InstanceHolder() {
        }
    }
}
