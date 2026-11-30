package androidx.biometric;

import android.app.KeyguardManager;
import android.content.Context;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
class KeyguardUtils {

    private static class Api16Impl {
        private Api16Impl() {
        }

        static boolean isKeyguardSecure(KeyguardManager r0) {
            return r0.isKeyguardSecure();
        }
    }

    private static class Api23Impl {
        private Api23Impl() {
        }

        static KeyguardManager getKeyguardManager(Context r1) {
            return (KeyguardManager) r1.getSystemService(KeyguardManager.class);
        }

        static boolean isDeviceSecure(KeyguardManager r0) {
            return r0.isDeviceSecure();
        }
    }

    private KeyguardUtils() {
    }

    static KeyguardManager getKeyguardManager(Context r0) {
        return Api23Impl.getKeyguardManager(r0);
    }

    static boolean isDeviceSecuredWithCredential(Context r0) {
        KeyguardManager r1 = getKeyguardManager(r0);
        if (r1 != null) goto L7;
        return false;
    L7:
        return Api23Impl.isDeviceSecure(r1);
    }
}
