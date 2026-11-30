package com.coroutines;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public interface InMobileLocalModelLogCallback extends InMobileCallback<MLScoringLog> {

    /* JADX INFO: renamed from: к043Aк043A043A043A043A, reason: contains not printable characters */
    public static final int f21043A043A043A043A043A = 0;

    /* JADX INFO: renamed from: кк043A043A043A043A043A, reason: contains not printable characters */
    public static final int f22043A043A043A043A043A = 1;

    /* JADX INFO: renamed from: ккк043A043A043A043A, reason: contains not printable characters */
    public static final int f23043A043A043A043A = 35;

    /* JADX INFO: renamed from: т0442ттттт, reason: contains not printable characters */
    public static final int f240442 = 2;

    /* JADX INFO: renamed from: onComplete, reason: avoid collision after fix types in other method */
    void onComplete2(MLScoringLog mLScoringLog, InMobileException inMobileException);

    @Override // com.coroutines.InMobileCallback
    /* bridge */ /* synthetic */ default void onComplete(MLScoringLog mLScoringLog, InMobileException inMobileException) {
        MLScoringLog mLScoringLog2 = mLScoringLog;
        int i = f23043A043A043A043A;
        int i2 = f22043A043A043A043A043A;
        int i3 = f240442;
        if (((i + i2) * i) % i3 != f21043A043A043A043A043A) {
            if ((i * (i2 + i)) % i3 != 0) {
                f21043A043A043A043A043A = 32;
            }
            f21043A043A043A043A043A = 21;
        }
        onComplete2(mLScoringLog2, inMobileException);
    }
}
