package androidx.biometric;

/* JADX INFO: compiled from: AuthenticatorUtils.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class b {
    static String a(int i5) {
        if (i5 == 15) {
            return "BIOMETRIC_STRONG";
        }
        if (i5 == 255) {
            return "BIOMETRIC_WEAK";
        }
        if (i5 == 32768) {
            return "DEVICE_CREDENTIAL";
        }
        if (i5 != 32783) {
            return i5 != 33023 ? String.valueOf(i5) : "BIOMETRIC_WEAK | DEVICE_CREDENTIAL";
        }
        return "BIOMETRIC_STRONG | DEVICE_CREDENTIAL";
    }

    static int b(BiometricPrompt.d dVar, BiometricPrompt.c cVar) {
        if (dVar.a() != 0) {
            return dVar.a();
        }
        int i5 = cVar != null ? 15 : 255;
        return dVar.g() ? 32768 | i5 : i5;
    }

    static boolean c(int i5) {
        return (i5 & 32768) != 0;
    }

    static boolean d(int i5) {
        return (i5 & 32767) != 0;
    }

    static boolean e(int i5) {
        return i5 == 15 || i5 == 255 || i5 == 32768 || i5 == 32783 || i5 == 33023 || i5 == 0;
    }

    static boolean f(int i5) {
        return (i5 & 255) == 255;
    }
}
