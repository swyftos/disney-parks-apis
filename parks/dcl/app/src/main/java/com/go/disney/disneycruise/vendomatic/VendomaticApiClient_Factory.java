package com.go.disney.disneycruise.vendomatic;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes5.dex */
public final class VendomaticApiClient_Factory implements Factory<VendomaticApiClient> {
    @Override // javax.inject.Provider
    public VendomaticApiClient get() {
        return newInstance();
    }

    public static VendomaticApiClient_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static VendomaticApiClient newInstance() {
        return new VendomaticApiClient();
    }

    private static final class InstanceHolder {
        static final VendomaticApiClient_Factory INSTANCE = new VendomaticApiClient_Factory();

        private InstanceHolder() {
        }
    }
}
