package com.urbanairship.util;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class UAHttpStatusUtil {
    public static boolean inSuccessRange(int i) {
        return i / 100 == 2;
    }

    public static boolean inRedirectionRange(int i) {
        return i / 100 == 3;
    }

    public static boolean inClientErrorRange(int i) {
        return i / 100 == 4;
    }

    public static boolean inServerErrorRange(int i) {
        return i / 100 == 5;
    }
}
