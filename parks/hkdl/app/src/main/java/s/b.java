package s;

import android.os.Build;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class b {
    static String a(int i6) {
        if (i6 == 15) {
            return "BIOMETRIC_STRONG";
        }
        if (i6 == 255) {
            return "BIOMETRIC_WEAK";
        }
        if (i6 == 32768) {
            return "DEVICE_CREDENTIAL";
        }
        if (i6 != 32783) {
            return i6 != 33023 ? String.valueOf(i6) : "BIOMETRIC_WEAK | DEVICE_CREDENTIAL";
        }
        return "BIOMETRIC_STRONG | DEVICE_CREDENTIAL";
    }

    static int b(f.d dVar, f.c cVar) {
        if (dVar.a() != 0) {
            return dVar.a();
        }
        int i6 = cVar != null ? 15 : 255;
        return dVar.g() ? 32768 | i6 : i6;
    }

    static boolean c(int i6) {
        return (i6 & 32768) != 0;
    }

    static boolean d(int i6) {
        return (i6 & 32767) != 0;
    }

    static boolean e(int i6) {
        if (i6 != 15 && i6 != 255) {
            if (i6 == 32768) {
                return Build.VERSION.SDK_INT >= 30;
            }
            if (i6 != 32783) {
                return i6 == 33023 || i6 == 0;
            }
            return Build.VERSION.SDK_INT > 29;
        }
        return true;
    }

    static boolean f(int i6) {
        return (i6 & 255) == 255;
    }
}
