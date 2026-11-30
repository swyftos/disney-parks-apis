package com.couchbase.lite.internal.core;

import com.couchbase.lite.CBLError;
import com.couchbase.lite.CouchbaseLiteException;
import com.couchbase.lite.internal.core.impl.NativeC4Key;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class C4Key {
    private static final NativeImpl NATIVE_IMPL = new NativeC4Key();

    public interface NativeImpl {
        byte[] nPbkdf2(String str);
    }

    private C4Key() {
    }

    public static byte[] getPbkdf2Key(String str) throws CouchbaseLiteException {
        byte[] bArrNPbkdf2 = NATIVE_IMPL.nPbkdf2(str);
        if (bArrNPbkdf2 != null) {
            return bArrNPbkdf2;
        }
        throw new CouchbaseLiteException("Could not generate key", CBLError.Domain.CBLITE, 22);
    }
}
