package org.bouncycastle.bcpg.sig;

import org.bouncycastle.bcpg.SignatureSubpacket;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes6.dex */
public class Features extends SignatureSubpacket {
    public static final byte FEATURE_AEAD_ENCRYPTED_DATA = 2;
    public static final byte FEATURE_MODIFICATION_DETECTION = 1;
    public static final byte FEATURE_VERSION_5_PUBLIC_KEY = 4;

    public Features(boolean z, byte b) {
        super(30, z, false, featureToByteArray(b));
    }

    public Features(boolean z, int i) {
        super(30, z, false, featureToByteArray((byte) i));
    }

    public Features(boolean z, boolean z2, byte[] bArr) {
        super(30, z, z2, bArr);
    }

    private static final byte[] featureToByteArray(byte b) {
        return new byte[]{b};
    }

    public byte getFeatures() {
        return this.data[0];
    }

    public boolean supportsFeature(byte b) {
        return (this.data[0] & b) != 0;
    }

    public boolean supportsModificationDetection() {
        return supportsFeature((byte) 1);
    }
}
