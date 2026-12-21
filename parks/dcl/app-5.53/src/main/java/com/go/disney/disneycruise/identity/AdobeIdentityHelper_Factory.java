package com.go.disney.disneycruise.identity;

import dagger.internal.Factory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AdobeIdentityHelper_Factory implements Factory<AdobeIdentityHelper> {
    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AdobeIdentityHelper m1146get() {
        return newInstance();
    }

    public static AdobeIdentityHelper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AdobeIdentityHelper newInstance() {
        return new AdobeIdentityHelper();
    }

    private static final class InstanceHolder {
        static final AdobeIdentityHelper_Factory INSTANCE = new AdobeIdentityHelper_Factory();

        private InstanceHolder() {
        }
    }
}
