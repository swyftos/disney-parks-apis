package com.go.disney.disneycruise.util;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes5.dex */
public final class ResponseErrorHelper_Factory implements Factory<ResponseErrorHelper> {
    @Override // javax.inject.Provider
    public ResponseErrorHelper get() {
        return newInstance();
    }

    public static ResponseErrorHelper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ResponseErrorHelper newInstance() {
        return new ResponseErrorHelper();
    }

    private static final class InstanceHolder {
        static final ResponseErrorHelper_Factory INSTANCE = new ResponseErrorHelper_Factory();

        private InstanceHolder() {
        }
    }
}
