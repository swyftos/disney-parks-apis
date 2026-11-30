package com.assaabloy.seos.c.a;

import com.assaabloy.seos.access.crypto.EncryptionAlgorithm;
import com.assaabloy.seos.access.crypto.SymmetricKeyBc;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.params.KeyParameter;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class j extends SymmetricKeyBc {
    private static int b = 0;
    private static int e = 1;
    private final byte[] d;

    public j(byte[] bArr) {
        super(EncryptionAlgorithm.AES_128, (CipherParameters) new KeyParameter(bArr));
        this.d = (byte[]) bArr.clone();
    }

    @Override // com.assaabloy.seos.access.crypto.SymmetricKeyBc, com.assaabloy.seos.access.crypto.SymmetricKey
    public final byte[] getBytes() throws CloneNotSupportedException {
        int i = b + 15;
        e = i % 128;
        int i2 = i % 2;
        byte[] bArr = this.d;
        if (i2 != 0) {
            return (byte[]) bArr.clone();
        }
        bArr.clone();
        throw null;
    }
}
