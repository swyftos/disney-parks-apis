package androidx.biometric;

import android.content.Context;
import android.content.pm.PackageManager;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
class PackageUtils {

    private static class Api23Impl {
        private Api23Impl() {
        }

        static boolean hasSystemFeatureFingerprint(PackageManager r1) {
            return r1.hasSystemFeature("android.hardware.fingerprint");
        }
    }

    private PackageUtils() {
    }

    static boolean hasSystemFeatureFingerprint(Context r1) {
        if (r1 != null) goto L4;
        return false;
    L4:
        if (r1.getPackageManager() != null) goto L6;
        return false;
    L6:
        if (Api23Impl.hasSystemFeatureFingerprint(r1.getPackageManager()) == false) goto L12;
        return true;
    L12:
        return false;
    }
}
