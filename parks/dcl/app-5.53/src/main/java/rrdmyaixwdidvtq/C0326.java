package rrdmyaixwdidvtq;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ρρτρρρρ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class C0326 {

    /* JADX INFO: renamed from: Е041504150415ЕЕЕ, reason: contains not printable characters */
    public static boolean f1306041504150415 = false;

    /* JADX INFO: renamed from: Е0415Е0415ЕЕЕ, reason: contains not printable characters */
    public static long f130704150415 = 8064911702256475394L;

    /* JADX INFO: renamed from: Е0415ЕЕ0415ЕЕ, reason: contains not printable characters */
    public static Object f130804150415 = new Object();

    /* JADX INFO: renamed from: ЕЕ04150415ЕЕЕ, reason: contains not printable characters */
    public static long f130904150415 = -1723653565873072076L;

    /* JADX INFO: renamed from: ЕЕЕЕ0415ЕЕ, reason: contains not printable characters */
    public static long f13100415 = 2;

    /* JADX INFO: renamed from: Е041504150415ЕЕ0415, reason: contains not printable characters */
    public static long m31670415041504150415(long j, int i) {
        return (j >> (64 - i)) | (j << i);
    }

    /* JADX INFO: renamed from: Е0415Е0415ЕЕ0415, reason: contains not printable characters */
    public static long m3168041504150415() {
        long j = f130704150415;
        long j2 = f130904150415;
        long j3 = j + j2;
        long j4 = j2 ^ j;
        f130704150415 = (m31670415041504150415(j, 55) ^ j4) ^ (j4 << 14);
        f130904150415 = m31670415041504150415(j4, 36);
        return j3;
    }

    /* JADX INFO: renamed from: ЕЕ04150415ЕЕ0415, reason: contains not printable characters */
    public static int m3169041504150415() {
        if (!f1306041504150415) {
            synchronized (f130804150415) {
                try {
                    if (!f1306041504150415) {
                        for (long j = 0; j < 10; j++) {
                            f13100415 = m3168041504150415();
                        }
                        f1306041504150415 = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return (int) f13100415;
    }
}
