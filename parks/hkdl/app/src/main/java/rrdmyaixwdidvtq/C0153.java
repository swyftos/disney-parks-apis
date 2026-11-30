package rrdmyaixwdidvtq;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ρτρρρρρ, reason: contains not printable characters */
/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class C0153 {

    /* JADX INFO: renamed from: Е04150415ЕЕЕЕ, reason: contains not printable characters */
    public static long f21204150415 = 1;

    /* JADX INFO: renamed from: Е0415ЕЕЕЕЕ, reason: contains not printable characters */
    public static long f2130415 = -6924639281946888540L;

    /* JADX INFO: renamed from: ЕЕ0415ЕЕЕЕ, reason: contains not printable characters */
    public static boolean f2140415 = false;

    /* JADX INFO: renamed from: ЕЕЕ0415ЕЕЕ, reason: contains not printable characters */
    public static Object f2150415 = new Object();

    /* JADX INFO: renamed from: Е04150415ЕЕЕ0415, reason: contains not printable characters */
    public static long m1828041504150415() {
        long j = f2130415 - 7046029254386353131L;
        f2130415 = j;
        long j2 = (j ^ (j >> 30)) * (-4658895280553007687L);
        long j3 = (j2 ^ (j2 >> 27)) * (-7723592293110705685L);
        return j3 ^ (j3 >> 31);
    }

    /* JADX INFO: renamed from: ЕЕЕ0415ЕЕ0415, reason: contains not printable characters */
    public static int m182904150415() {
        if (!f2140415) {
            synchronized (f2150415) {
                try {
                    if (!f2140415) {
                        for (long j = 0; j < 10; j++) {
                            f21204150415 = m1828041504150415();
                        }
                        f2140415 = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return (int) f21204150415;
    }
}
