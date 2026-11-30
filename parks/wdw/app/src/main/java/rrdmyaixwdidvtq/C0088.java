package rrdmyaixwdidvtq;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ρτρρρρρ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes10.dex */
public class C0088 {

    /* JADX INFO: renamed from: Е04150415ЕЕЕЕ, reason: contains not printable characters */
    public static long f19204150415 = 1;

    /* JADX INFO: renamed from: Е0415ЕЕЕЕЕ, reason: contains not printable characters */
    public static long f1930415 = -6924639281946888540L;

    /* JADX INFO: renamed from: ЕЕ0415ЕЕЕЕ, reason: contains not printable characters */
    public static boolean f1940415 = false;

    /* JADX INFO: renamed from: ЕЕЕ0415ЕЕЕ, reason: contains not printable characters */
    public static Object f1950415 = new Object();

    /* JADX INFO: renamed from: Е04150415ЕЕЕ0415, reason: contains not printable characters */
    public static long m399041504150415() {
        long j = f1930415 - 7046029254386353131L;
        f1930415 = j;
        long j2 = (j ^ (j >> 30)) * (-4658895280553007687L);
        long j3 = (j2 ^ (j2 >> 27)) * (-7723592293110705685L);
        return j3 ^ (j3 >> 31);
    }

    /* JADX INFO: renamed from: ЕЕЕ0415ЕЕ0415, reason: contains not printable characters */
    public static int m40004150415() {
        if (!f1940415) {
            synchronized (f1950415) {
                try {
                    if (!f1940415) {
                        for (long j = 0; j < 10; j++) {
                            f19204150415 = m399041504150415();
                        }
                        f1940415 = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return (int) f19204150415;
    }
}
