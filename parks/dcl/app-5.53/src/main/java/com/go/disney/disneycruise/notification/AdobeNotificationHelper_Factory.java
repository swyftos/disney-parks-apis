package com.go.disney.disneycruise.notification;

import dagger.internal.Factory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AdobeNotificationHelper_Factory implements Factory<AdobeNotificationHelper> {
    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AdobeNotificationHelper m1161get() {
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
