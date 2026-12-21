package com.inmobile;

import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public interface InMobileStringObjectMapCallback extends InMobileCallback<Map<String, Object>> {

    /* JADX INFO: renamed from: т0442044204420442тт, reason: contains not printable characters */
    public static final int f260442044204420442 = 2;

    /* JADX INFO: renamed from: т0442т04420442тт, reason: contains not printable characters */
    public static final int f27044204420442 = 92;

    /* JADX INFO: renamed from: тт044204420442тт, reason: contains not printable characters */
    public static final int f28044204420442 = 1;

    /* JADX INFO: renamed from: ттттт0442т, reason: contains not printable characters */
    public static final int f290442 = 0;

    @Override // com.inmobile.InMobileCallback
    /* bridge */ /* synthetic */ default void onComplete(Map<String, Object> map, InMobileException inMobileException) {
        int i = f27044204420442;
        int i2 = (f28044204420442 + i) * i;
        int i3 = f260442044204420442;
        if (i2 % i3 != 0) {
            f28044204420442 = 8;
        }
        Map<String, Object> map2 = map;
        if (((f28044204420442 + i) * i) % i3 != f290442) {
            f290442 = 40;
        }
        onComplete2(map2, inMobileException);
    }

    /* JADX INFO: renamed from: onComplete, reason: avoid collision after fix types in other method */
    void onComplete2(Map<String, Object> map, InMobileException inMobileException);
}
