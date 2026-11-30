package com.go.disney.disneycruise.identity;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes5.dex */
public final class AdobeIdentityHelper_Factory implements Factory<AdobeIdentityHelper> {
    @Override // javax.inject.Provider
    public AdobeIdentityHelper get() {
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
