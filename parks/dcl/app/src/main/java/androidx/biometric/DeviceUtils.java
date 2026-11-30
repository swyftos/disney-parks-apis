package androidx.biometric;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
class DeviceUtils {
    static boolean shouldDelayShowingPrompt(Context context, String str) {
        return false;
    }

    static boolean shouldHideFingerprintDialog(Context context, String str) {
        return false;
    }

    static boolean shouldUseFingerprintForCrypto(Context context, String str, String str2) {
        return false;
    }

    private DeviceUtils() {
    }
}
