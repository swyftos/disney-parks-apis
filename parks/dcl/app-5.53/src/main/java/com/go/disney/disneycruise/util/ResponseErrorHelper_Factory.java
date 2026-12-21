package com.go.disney.disneycruise.util;

import dagger.internal.Factory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ResponseErrorHelper_Factory implements Factory<ResponseErrorHelper> {
    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResponseErrorHelper m1723get() {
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
