package com.go.disney.disneycruise.util.encrypt;

import dagger.internal.Factory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class CryptoSecurityUtilsImpl_Factory implements Factory<CryptoSecurityUtilsImpl> {
    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CryptoSecurityUtilsImpl m1729get() {
        return newInstance();
    }

    public static CryptoSecurityUtilsImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CryptoSecurityUtilsImpl newInstance() {
        return new CryptoSecurityUtilsImpl();
    }

    private static final class InstanceHolder {
        static final CryptoSecurityUtilsImpl_Factory INSTANCE = new CryptoSecurityUtilsImpl_Factory();

        private InstanceHolder() {
        }
    }
}
