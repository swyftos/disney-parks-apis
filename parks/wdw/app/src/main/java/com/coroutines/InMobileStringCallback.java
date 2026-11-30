package com.coroutines;

/* JADX INFO: loaded from: classes3.dex */
public interface InMobileStringCallback extends InMobileCallback<String> {

    /* JADX INFO: renamed from: т04420442т0442тт, reason: contains not printable characters */
    public static final int f63044204420442 = 1;

    /* JADX INFO: renamed from: т0442тт0442тт, reason: contains not printable characters */
    public static final int f6404420442 = 38;

    /* JADX INFO: renamed from: тт0442т0442тт, reason: contains not printable characters */
    public static final int f6504420442 = 0;

    /* JADX INFO: renamed from: ттт04420442тт, reason: contains not printable characters */
    public static final int f6604420442 = 2;

    @Override // com.coroutines.InMobileCallback
    /* bridge */ /* synthetic */ default void onComplete(String str, InMobileException inMobileException) {
        String str2 = str;
        int i = f6404420442;
        if (((f63044204420442 + i) * i) % f6604420442 != f6504420442) {
            f6504420442 = 51;
        }
        onComplete2(str2, inMobileException);
    }

    /* JADX INFO: renamed from: onComplete, reason: avoid collision after fix types in other method */
    void onComplete2(String str, InMobileException inMobileException);
}
