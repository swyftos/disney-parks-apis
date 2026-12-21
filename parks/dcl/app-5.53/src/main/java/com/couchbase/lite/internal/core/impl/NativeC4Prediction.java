package com.couchbase.lite.internal.core.impl;

import com.couchbase.lite.internal.core.C4Prediction;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class NativeC4Prediction implements C4Prediction.NativeImpl {
    private static native void registerModel(String str, long j);

    private static native void unregisterModel(String str);

    @Override // com.couchbase.lite.internal.core.C4Prediction.NativeImpl
    public void nRegisterModel(String str, long j) {
        registerModel(str, j);
    }

    @Override // com.couchbase.lite.internal.core.C4Prediction.NativeImpl
    public void nUnregisterModel(String str) {
        unregisterModel(str);
    }
}
