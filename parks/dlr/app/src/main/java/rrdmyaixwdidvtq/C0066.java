package rrdmyaixwdidvtq;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ρτρρρρρ, reason: contains not printable characters */
/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class C0066 {

    /* JADX INFO: renamed from: Е04150415ЕЕЕЕ, reason: contains not printable characters */
    public static long f21104150415 = 1;

    /* JADX INFO: renamed from: Е0415ЕЕЕЕЕ, reason: contains not printable characters */
    public static long f2120415 = -6924639281946888540L;

    /* JADX INFO: renamed from: ЕЕ0415ЕЕЕЕ, reason: contains not printable characters */
    public static boolean f2130415 = false;

    /* JADX INFO: renamed from: ЕЕЕ0415ЕЕЕ, reason: contains not printable characters */
    public static Object f2140415 = new Object();

    /* JADX INFO: renamed from: Е04150415ЕЕЕ0415, reason: contains not printable characters */
    public static long m1431041504150415() {
        long j = f2120415 - 7046029254386353131L;
        f2120415 = j;
        long j2 = (j ^ (j >> 30)) * (-4658895280553007687L);
        long j3 = (j2 ^ (j2 >> 27)) * (-7723592293110705685L);
        return j3 ^ (j3 >> 31);
    }

    /* JADX INFO: renamed from: ЕЕЕ0415ЕЕ0415, reason: contains not printable characters */
    public static int m143204150415() {
        if (!f2130415) {
            synchronized (f2140415) {
                try {
                    if (!f2130415) {
                        for (long j = 0; j < 10; j++) {
                            f21104150415 = m1431041504150415();
                        }
                        f2130415 = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return (int) f21104150415;
    }
}
