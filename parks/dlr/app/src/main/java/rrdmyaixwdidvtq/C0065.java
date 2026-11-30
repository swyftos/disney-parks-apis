package rrdmyaixwdidvtq;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ρρτρρρρ, reason: contains not printable characters */
/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class C0065 {

    /* JADX INFO: renamed from: Е041504150415ЕЕЕ, reason: contains not printable characters */
    public static boolean f206041504150415 = false;

    /* JADX INFO: renamed from: Е0415Е0415ЕЕЕ, reason: contains not printable characters */
    public static long f20704150415 = 8064911702256475394L;

    /* JADX INFO: renamed from: Е0415ЕЕ0415ЕЕ, reason: contains not printable characters */
    public static Object f20804150415 = new Object();

    /* JADX INFO: renamed from: ЕЕ04150415ЕЕЕ, reason: contains not printable characters */
    public static long f20904150415 = -1723653565873072076L;

    /* JADX INFO: renamed from: ЕЕЕЕ0415ЕЕ, reason: contains not printable characters */
    public static long f2100415 = 2;

    /* JADX INFO: renamed from: Е041504150415ЕЕ0415, reason: contains not printable characters */
    public static long m14280415041504150415(long j, int i) {
        return (j >> (64 - i)) | (j << i);
    }

    /* JADX INFO: renamed from: Е0415Е0415ЕЕ0415, reason: contains not printable characters */
    public static long m1429041504150415() {
        long j = f20704150415;
        long j2 = f20904150415;
        long j3 = j + j2;
        long j4 = j2 ^ j;
        f20704150415 = (m14280415041504150415(j, 55) ^ j4) ^ (j4 << 14);
        f20904150415 = m14280415041504150415(j4, 36);
        return j3;
    }

    /* JADX INFO: renamed from: ЕЕ04150415ЕЕ0415, reason: contains not printable characters */
    public static int m1430041504150415() {
        if (!f206041504150415) {
            synchronized (f20804150415) {
                try {
                    if (!f206041504150415) {
                        for (long j = 0; j < 10; j++) {
                            f2100415 = m1429041504150415();
                        }
                        f206041504150415 = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return (int) f2100415;
    }
}
