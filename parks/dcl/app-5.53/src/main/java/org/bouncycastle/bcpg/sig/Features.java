package org.bouncycastle.bcpg.sig;

import org.bouncycastle.bcpg.SignatureSubpacket;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class Features extends SignatureSubpacket {
    public static final byte FEATURE_MODIFICATION_DETECTION = 1;

    public Features(boolean z, byte b) {
        super(30, z, false, featureToByteArray(b));
    }

    public Features(boolean z, boolean z2, byte[] bArr) {
        super(30, z, z2, bArr);
    }

    private static final byte[] featureToByteArray(byte b) {
        return new byte[]{b};
    }

    private void setSupportsFeature(byte b, boolean z) {
        if (b == 0) {
            throw new IllegalArgumentException("feature == 0");
        }
        if (supportsFeature(b) == z) {
            return;
        }
        if (z) {
            byte[] bArr = this.data;
            byte[] bArr2 = new byte[bArr.length + 1];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            bArr2[this.data.length] = b;
            this.data = bArr2;
            return;
        }
        int i = 0;
        while (true) {
            byte[] bArr3 = this.data;
            if (i >= bArr3.length) {
                return;
            }
            if (bArr3[i] == b) {
                int length = bArr3.length - 1;
                byte[] bArr4 = new byte[length];
                System.arraycopy(bArr3, 0, bArr4, 0, i);
                System.arraycopy(this.data, i + 1, bArr4, i, length - i);
                this.data = bArr4;
                return;
            }
            i++;
        }
    }

    public boolean supportsFeature(byte b) {
        int i = 0;
        while (true) {
            byte[] bArr = this.data;
            if (i >= bArr.length) {
                return false;
            }
            if (bArr[i] == b) {
                return true;
            }
            i++;
        }
    }

    public boolean supportsModificationDetection() {
        return supportsFeature((byte) 1);
    }
}
