package com.inmobile;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public interface InMobileStringCallback extends InMobileCallback<String> {

    /* JADX INFO: renamed from: т04420442т0442тт, reason: contains not printable characters */
    public static final int f22044204420442 = 1;

    /* JADX INFO: renamed from: т0442тт0442тт, reason: contains not printable characters */
    public static final int f2304420442 = 38;

    /* JADX INFO: renamed from: тт0442т0442тт, reason: contains not printable characters */
    public static final int f2404420442 = 0;

    /* JADX INFO: renamed from: ттт04420442тт, reason: contains not printable characters */
    public static final int f2504420442 = 2;

    @Override // com.inmobile.InMobileCallback
    /* bridge */ /* synthetic */ default void onComplete(String str, InMobileException inMobileException) {
        String str2 = str;
        int i = f2304420442;
        if (((f22044204420442 + i) * i) % f2504420442 != f2404420442) {
            f2404420442 = 51;
        }
        onComplete2(str2, inMobileException);
    }

    /* JADX INFO: renamed from: onComplete, reason: avoid collision after fix types in other method */
    void onComplete2(String str, InMobileException inMobileException);
}
