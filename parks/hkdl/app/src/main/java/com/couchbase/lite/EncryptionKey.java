package com.couchbase.lite;

import com.couchbase.lite.internal.core.C4Key;
import com.couchbase.lite.internal.core.C4Replicator;
import com.couchbase.lite.internal.utils.Preconditions;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class EncryptionKey {
    private final byte[] key;

    public EncryptionKey(byte[] bArr) {
        Preconditions.assertNotNull(bArr, "key");
        if (bArr.length != 32) {
            throw new IllegalArgumentException("Key size is invalid. Key must be a 256-bit (32-byte) key.");
        }
        byte[] bArr2 = new byte[32];
        this.key = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, 32);
    }

    byte[] getKey() {
        byte[] bArr = this.key;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    public EncryptionKey(String str) {
        Preconditions.assertNotNull(str, C4Replicator.REPLICATOR_AUTH_PASSWORD);
        try {
            this.key = C4Key.getPbkdf2Key(str);
        } catch (CouchbaseLiteException e) {
            throw new IllegalArgumentException(e.getMessage(), e);
        }
    }
}
