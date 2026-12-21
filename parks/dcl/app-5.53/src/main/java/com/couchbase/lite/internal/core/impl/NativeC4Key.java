package com.couchbase.lite.internal.core.impl;

import com.couchbase.lite.internal.core.C4Key;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class NativeC4Key implements C4Key.NativeImpl {
    private static native byte[] pbkdf2(String str);

    @Override // com.couchbase.lite.internal.core.C4Key.NativeImpl
    public byte[] nPbkdf2(String str) {
        return pbkdf2(str);
    }
}
