package org.bouncycastle.bcpg.sig;

import org.bouncycastle.bcpg.SignatureSubpacket;
import org.bouncycastle.util.Arrays;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes6.dex */
public class SignatureTarget extends SignatureSubpacket {
    public SignatureTarget(boolean z, int i, int i2, byte[] bArr) {
        super(31, z, false, Arrays.concatenate(new byte[]{(byte) i, (byte) i2}, bArr));
    }

    public SignatureTarget(boolean z, boolean z2, byte[] bArr) {
        super(31, z, z2, bArr);
    }

    public int getHashAlgorithm() {
        return this.data[1] & 255;
    }

    public byte[] getHashData() {
        byte[] bArr = this.data;
        return Arrays.copyOfRange(bArr, 2, bArr.length);
    }

    public int getPublicKeyAlgorithm() {
        return this.data[0] & 255;
    }
}
