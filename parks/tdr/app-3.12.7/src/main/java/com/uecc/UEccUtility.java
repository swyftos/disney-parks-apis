package com.uecc;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class UEccUtility {
    static {
        System.loadLibrary("micro_ecc");
    }

    private static native byte jniMakeKey(byte[] bArr, byte[] bArr2);

    private static native byte jniSharedSecret(byte[] bArr, byte[] bArr2, byte[] bArr3);

    private static native byte jniVerify(byte[] bArr, byte[] bArr2, byte[] bArr3);

    public boolean a(byte[] bArr, byte[] bArr2) {
        return jniMakeKey(bArr, bArr2) != 0;
    }

    public boolean b(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        return jniSharedSecret(bArr, bArr2, bArr3) != 0;
    }

    public boolean c(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        return jniVerify(bArr, bArr2, bArr3) != 0;
    }
}
