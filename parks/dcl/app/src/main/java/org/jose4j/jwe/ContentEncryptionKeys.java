package org.jose4j.jwe;

import org.jose4j.lang.ByteUtil;

/* JADX INFO: loaded from: classes7.dex */
public class ContentEncryptionKeys {
    private final byte[] contentEncryptionKey;
    private final byte[] encryptedKey;

    public ContentEncryptionKeys(byte[] bArr, byte[] bArr2) {
        this.contentEncryptionKey = bArr;
        this.encryptedKey = bArr2 == null ? ByteUtil.EMPTY_BYTES : bArr2;
    }
}
