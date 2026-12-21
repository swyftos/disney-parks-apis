package org.jose4j.jwe;

import org.jose4j.lang.ByteUtil;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class ContentEncryptionKeys {
    private final byte[] contentEncryptionKey;
    private final byte[] encryptedKey;

    public ContentEncryptionKeys(byte[] bArr, byte[] bArr2) {
        this.contentEncryptionKey = bArr;
        this.encryptedKey = bArr2 == null ? ByteUtil.EMPTY_BYTES : bArr2;
    }
}
