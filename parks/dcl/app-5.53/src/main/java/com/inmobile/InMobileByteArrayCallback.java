package com.inmobile;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public interface InMobileByteArrayCallback extends InMobileCallback<byte[]> {

    /* JADX INFO: renamed from: к043Aкк043Aк043A, reason: contains not printable characters */
    public static final int f0043A043A043A = 1;

    /* JADX INFO: renamed from: кк043Aк043Aк043A, reason: contains not printable characters */
    public static final int f1043A043A043A = 2;

    /* JADX INFO: renamed from: кккк043Aк043A, reason: contains not printable characters */
    public static final int f2043A043A = 19;

    @Override // com.inmobile.InMobileCallback
    /* bridge */ /* synthetic */ default void onComplete(byte[] bArr, InMobileException inMobileException) {
        int i = f2043A043A;
        int i2 = (f0043A043A043A + i) * i;
        int i3 = f1043A043A043A;
        if (i2 % i3 != 0) {
            f0043A043A043A = 44;
        }
        if ((i * (f0043A043A043A + i)) % i3 != 0) {
            f0043A043A043A = 13;
        }
        onComplete2(bArr, inMobileException);
    }

    /* JADX INFO: renamed from: onComplete, reason: avoid collision after fix types in other method */
    void onComplete2(byte[] bArr, InMobileException inMobileException);
}
