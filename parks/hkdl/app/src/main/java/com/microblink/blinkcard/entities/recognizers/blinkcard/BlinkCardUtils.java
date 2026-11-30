package com.microblink.blinkcard.entities.recognizers.blinkcard;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class BlinkCardUtils {
    public static c a(String str) {
        return c.values()[determineIssuerFromCardNumberPrefixNative(str)];
    }

    public static boolean b(String str) {
        return isValidCardNumberNative(str);
    }

    public static boolean c(String str) {
        return isValidIbanNative(str);
    }

    private static native int determineIssuerFromCardNumberPrefixNative(String str);

    private static native boolean isValidCardNumberNative(String str);

    private static native boolean isValidIbanNative(String str);
}
