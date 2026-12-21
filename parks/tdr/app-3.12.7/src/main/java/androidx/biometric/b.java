package androidx.biometric;

/* JADX INFO: compiled from: AuthenticatorUtils.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class b {
    static String a(int i10) {
        if (i10 == 15) {
            return "BIOMETRIC_STRONG";
        }
        if (i10 == 255) {
            return "BIOMETRIC_WEAK";
        }
        if (i10 == 32768) {
            return "DEVICE_CREDENTIAL";
        }
        if (i10 != 32783) {
            return i10 != 33023 ? String.valueOf(i10) : "BIOMETRIC_WEAK | DEVICE_CREDENTIAL";
        }
        return "BIOMETRIC_STRONG | DEVICE_CREDENTIAL";
    }

    static int b(BiometricPrompt.d dVar, BiometricPrompt.c cVar) {
        if (dVar.a() != 0) {
            return dVar.a();
        }
        int i10 = cVar != null ? 15 : 255;
        return dVar.g() ? 32768 | i10 : i10;
    }

    static boolean c(int i10) {
        return (i10 & 32768) != 0;
    }

    static boolean d(int i10) {
        return (i10 & 32767) != 0;
    }

    static boolean e(int i10) {
        return i10 == 15 || i10 == 255 || i10 == 32768 || i10 == 32783 || i10 == 33023 || i10 == 0;
    }

    static boolean f(int i10) {
        return (i10 & 255) == 255;
    }
}
