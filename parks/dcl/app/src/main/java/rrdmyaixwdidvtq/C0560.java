package rrdmyaixwdidvtq;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ρτρρρρρ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
public class C0560 {

    /* JADX INFO: renamed from: Е04150415ЕЕЕЕ, reason: contains not printable characters */
    public static long f397404150415 = 1;

    /* JADX INFO: renamed from: Е0415ЕЕЕЕЕ, reason: contains not printable characters */
    public static long f39750415 = -6924639281946888540L;

    /* JADX INFO: renamed from: ЕЕ0415ЕЕЕЕ, reason: contains not printable characters */
    public static boolean f39760415 = false;

    /* JADX INFO: renamed from: ЕЕЕ0415ЕЕЕ, reason: contains not printable characters */
    public static Object f39770415 = new Object();

    /* JADX INFO: renamed from: Е04150415ЕЕЕ0415, reason: contains not printable characters */
    public static long m10500041504150415() {
        long j = f39750415 - 7046029254386353131L;
        f39750415 = j;
        long j2 = (j ^ (j >> 30)) * (-4658895280553007687L);
        long j3 = (j2 ^ (j2 >> 27)) * (-7723592293110705685L);
        return j3 ^ (j3 >> 31);
    }

    /* JADX INFO: renamed from: ЕЕЕ0415ЕЕ0415, reason: contains not printable characters */
    public static int m1050104150415() {
        if (!f39760415) {
            synchronized (f39770415) {
                try {
                    if (!f39760415) {
                        for (long j = 0; j < 10; j++) {
                            f397404150415 = m10500041504150415();
                        }
                        f39760415 = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return (int) f397404150415;
    }
}
