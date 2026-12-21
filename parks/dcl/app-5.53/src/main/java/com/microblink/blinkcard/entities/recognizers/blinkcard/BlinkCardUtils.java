package com.microblink.blinkcard.entities.recognizers.blinkcard;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class BlinkCardUtils {
    public static Issuer determineIssuerFromCardNumberPrefix(String str) {
        return Issuer.values()[determineIssuerFromCardNumberPrefixNative(str)];
    }

    private static native int determineIssuerFromCardNumberPrefixNative(String str);

    public static boolean isValidCardNumber(String str) {
        return isValidCardNumberNative(str);
    }

    private static native boolean isValidCardNumberNative(String str);

    public static boolean isValidIban(String str) {
        return isValidIbanNative(str);
    }

    private static native boolean isValidIbanNative(String str);
}
