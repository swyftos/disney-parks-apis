package rrdmyaixwdidvtq;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ρτρρρρρ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class C0327 {

    /* JADX INFO: renamed from: Е04150415ЕЕЕЕ, reason: contains not printable characters */
    public static long f131104150415 = 1;

    /* JADX INFO: renamed from: Е0415ЕЕЕЕЕ, reason: contains not printable characters */
    public static long f13120415 = -6924639281946888540L;

    /* JADX INFO: renamed from: ЕЕ0415ЕЕЕЕ, reason: contains not printable characters */
    public static boolean f13130415 = false;

    /* JADX INFO: renamed from: ЕЕЕ0415ЕЕЕ, reason: contains not printable characters */
    public static Object f13140415 = new Object();

    /* JADX INFO: renamed from: Е04150415ЕЕЕ0415, reason: contains not printable characters */
    public static long m3170041504150415() {
        long j = f13120415 - 7046029254386353131L;
        f13120415 = j;
        long j2 = (j ^ (j >> 30)) * (-4658895280553007687L);
        long j3 = (j2 ^ (j2 >> 27)) * (-7723592293110705685L);
        return j3 ^ (j3 >> 31);
    }

    /* JADX INFO: renamed from: ЕЕЕ0415ЕЕ0415, reason: contains not printable characters */
    public static int m317104150415() {
        if (!f13130415) {
            synchronized (f13140415) {
                try {
                    if (!f13130415) {
                        for (long j = 0; j < 10; j++) {
                            f131104150415 = m3170041504150415();
                        }
                        f13130415 = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return (int) f131104150415;
    }
}
