package com.coroutines;

import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public interface InMobileStringObjectMapCallback extends InMobileCallback<Map<String, Object>> {

    /* JADX INFO: renamed from: т0442044204420442тт, reason: contains not printable characters */
    public static final int f360442044204420442 = 2;

    /* JADX INFO: renamed from: т0442т04420442тт, reason: contains not printable characters */
    public static final int f37044204420442 = 92;

    /* JADX INFO: renamed from: тт044204420442тт, reason: contains not printable characters */
    public static final int f38044204420442 = 1;

    /* JADX INFO: renamed from: ттттт0442т, reason: contains not printable characters */
    public static final int f390442 = 0;

    @Override // com.coroutines.InMobileCallback
    /* bridge */ /* synthetic */ default void onComplete(Map<String, Object> map, InMobileException inMobileException) {
        int i = f37044204420442;
        int i2 = (f38044204420442 + i) * i;
        int i3 = f360442044204420442;
        if (i2 % i3 != 0) {
            f38044204420442 = 8;
        }
        Map<String, Object> map2 = map;
        if (((f38044204420442 + i) * i) % i3 != f390442) {
            f390442 = 40;
        }
        onComplete2(map2, inMobileException);
    }

    /* JADX INFO: renamed from: onComplete, reason: avoid collision after fix types in other method */
    void onComplete2(Map<String, Object> map, InMobileException inMobileException);
}
