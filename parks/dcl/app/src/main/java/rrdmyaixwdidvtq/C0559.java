package rrdmyaixwdidvtq;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ρρτρρρρ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
public class C0559 {

    /* JADX INFO: renamed from: Е041504150415ЕЕЕ, reason: contains not printable characters */
    public static boolean f3969041504150415 = false;

    /* JADX INFO: renamed from: Е0415Е0415ЕЕЕ, reason: contains not printable characters */
    public static long f397004150415 = 8064911702256475394L;

    /* JADX INFO: renamed from: Е0415ЕЕ0415ЕЕ, reason: contains not printable characters */
    public static Object f397104150415 = new Object();

    /* JADX INFO: renamed from: ЕЕ04150415ЕЕЕ, reason: contains not printable characters */
    public static long f397204150415 = -1723653565873072076L;

    /* JADX INFO: renamed from: ЕЕЕЕ0415ЕЕ, reason: contains not printable characters */
    public static long f39730415 = 2;

    /* JADX INFO: renamed from: Е041504150415ЕЕ0415, reason: contains not printable characters */
    public static long m104970415041504150415(long j, int i) {
        return (j >> (64 - i)) | (j << i);
    }

    /* JADX INFO: renamed from: Е0415Е0415ЕЕ0415, reason: contains not printable characters */
    public static long m10498041504150415() {
        long j = f397004150415;
        long j2 = f397204150415;
        long j3 = j + j2;
        long j4 = j2 ^ j;
        f397004150415 = (m104970415041504150415(j, 55) ^ j4) ^ (j4 << 14);
        f397204150415 = m104970415041504150415(j4, 36);
        return j3;
    }

    /* JADX INFO: renamed from: ЕЕ04150415ЕЕ0415, reason: contains not printable characters */
    public static int m10499041504150415() {
        if (!f3969041504150415) {
            synchronized (f397104150415) {
                try {
                    if (!f3969041504150415) {
                        for (long j = 0; j < 10; j++) {
                            f39730415 = m10498041504150415();
                        }
                        f3969041504150415 = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return (int) f39730415;
    }
}
