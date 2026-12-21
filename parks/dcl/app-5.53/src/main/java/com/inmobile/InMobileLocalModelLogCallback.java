package com.inmobile;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public interface InMobileLocalModelLogCallback extends InMobileCallback<MLScoringLog> {

    /* JADX INFO: renamed from: к043Aк043A043A043A043A, reason: contains not printable characters */
    public static final int f11043A043A043A043A043A = 0;

    /* JADX INFO: renamed from: кк043A043A043A043A043A, reason: contains not printable characters */
    public static final int f12043A043A043A043A043A = 1;

    /* JADX INFO: renamed from: ккк043A043A043A043A, reason: contains not printable characters */
    public static final int f13043A043A043A043A = 35;

    /* JADX INFO: renamed from: т0442ттттт, reason: contains not printable characters */
    public static final int f140442 = 2;

    /* JADX INFO: renamed from: onComplete, reason: avoid collision after fix types in other method */
    void onComplete2(MLScoringLog mLScoringLog, InMobileException inMobileException);

    @Override // com.inmobile.InMobileCallback
    /* bridge */ /* synthetic */ default void onComplete(MLScoringLog mLScoringLog, InMobileException inMobileException) {
        MLScoringLog mLScoringLog2 = mLScoringLog;
        int i = f13043A043A043A043A;
        int i2 = f12043A043A043A043A043A;
        int i3 = f140442;
        if (((i + i2) * i) % i3 != f11043A043A043A043A043A) {
            if ((i * (i2 + i)) % i3 != 0) {
                f11043A043A043A043A043A = 32;
            }
            f11043A043A043A043A043A = 21;
        }
        onComplete2(mLScoringLog2, inMobileException);
    }
}
