package com.go.disney.disneycruise.util.encrypt;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes5.dex */
public final class CryptoSecurityUtilsImpl_Factory implements Factory<CryptoSecurityUtilsImpl> {
    @Override // javax.inject.Provider
    public CryptoSecurityUtilsImpl get() {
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
