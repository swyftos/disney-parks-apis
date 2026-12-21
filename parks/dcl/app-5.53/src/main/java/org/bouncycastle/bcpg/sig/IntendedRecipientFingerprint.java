package org.bouncycastle.bcpg.sig;

import org.bouncycastle.bcpg.SignatureSubpacket;
import org.bouncycastle.util.Arrays;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class IntendedRecipientFingerprint extends SignatureSubpacket {
    public IntendedRecipientFingerprint(boolean z, int i, byte[] bArr) {
        super(35, z, false, Arrays.concatenate(new byte[]{(byte) i}, bArr));
    }

    public IntendedRecipientFingerprint(boolean z, boolean z2, byte[] bArr) {
        super(35, z, z2, bArr);
    }

    public byte[] getFingerprint() {
        byte[] bArr = this.data;
        return Arrays.copyOfRange(bArr, 1, bArr.length);
    }

    public int getKeyVersion() {
        return this.data[0] & 255;
    }
}
