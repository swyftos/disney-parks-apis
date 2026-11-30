package com.couchbase.lite.internal.core.impl;

import com.couchbase.lite.internal.core.C4Key;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class NativeC4Key implements C4Key.NativeImpl {
    private static native byte[] pbkdf2(String str);

    @Override // com.couchbase.lite.internal.core.C4Key.NativeImpl
    public byte[] nPbkdf2(String str) {
        return pbkdf2(str);
    }
}
