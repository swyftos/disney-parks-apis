package rrdmyaixwdidvtq;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ρττρρρρ, reason: contains not printable characters */
/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class C0067 {

    /* JADX INFO: renamed from: Е04150415Е0415ЕЕ, reason: contains not printable characters */
    public static long f215041504150415 = -5547906869786170819L;

    /* JADX INFO: renamed from: Е0415Е04150415ЕЕ, reason: contains not printable characters */
    public static long f216041504150415 = 2;

    /* JADX INFO: renamed from: ЕЕ041504150415ЕЕ, reason: contains not printable characters */
    public static Object f217041504150415 = new Object();

    /* JADX INFO: renamed from: ЕЕ0415Е0415ЕЕ, reason: contains not printable characters */
    public static long f21804150415 = -3693884459871390448L;

    /* JADX INFO: renamed from: ЕЕЕ04150415ЕЕ, reason: contains not printable characters */
    public static boolean f21904150415 = false;

    /* JADX INFO: renamed from: Е0415Е04150415Е0415, reason: contains not printable characters */
    public static int m14330415041504150415() {
        if (!f21904150415) {
            synchronized (f217041504150415) {
                try {
                    if (!f21904150415) {
                        for (long j = 0; j < 10; j++) {
                            f216041504150415 = m1434041504150415();
                        }
                        f21904150415 = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return (int) f216041504150415;
    }

    /* JADX INFO: renamed from: ЕЕЕ04150415Е0415, reason: contains not printable characters */
    public static long m1434041504150415() {
        long j = f21804150415;
        long j2 = f215041504150415;
        long j3 = j2 + j;
        f21804150415 = j2;
        long j4 = j ^ (j << 23);
        f215041504150415 = ((j4 >> 18) ^ (j4 ^ j2)) ^ (j2 >> 5);
        return j3;
    }
}
