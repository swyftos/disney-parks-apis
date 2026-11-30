package rrdmyaixwdidvtq;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ρττρρρρ, reason: contains not printable characters */
/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class C0154 {

    /* JADX INFO: renamed from: Е04150415Е0415ЕЕ, reason: contains not printable characters */
    public static long f216041504150415 = -5547906869786170819L;

    /* JADX INFO: renamed from: Е0415Е04150415ЕЕ, reason: contains not printable characters */
    public static long f217041504150415 = 2;

    /* JADX INFO: renamed from: ЕЕ041504150415ЕЕ, reason: contains not printable characters */
    public static Object f218041504150415 = new Object();

    /* JADX INFO: renamed from: ЕЕ0415Е0415ЕЕ, reason: contains not printable characters */
    public static long f21904150415 = -3693884459871390448L;

    /* JADX INFO: renamed from: ЕЕЕ04150415ЕЕ, reason: contains not printable characters */
    public static boolean f22004150415 = false;

    /* JADX INFO: renamed from: Е0415Е04150415Е0415, reason: contains not printable characters */
    public static int m18300415041504150415() {
        if (!f22004150415) {
            synchronized (f218041504150415) {
                try {
                    if (!f22004150415) {
                        for (long j = 0; j < 10; j++) {
                            f217041504150415 = m1831041504150415();
                        }
                        f22004150415 = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return (int) f217041504150415;
    }

    /* JADX INFO: renamed from: ЕЕЕ04150415Е0415, reason: contains not printable characters */
    public static long m1831041504150415() {
        long j = f21904150415;
        long j2 = f216041504150415;
        long j3 = j2 + j;
        f21904150415 = j2;
        long j4 = j ^ (j << 23);
        f216041504150415 = ((j4 >> 18) ^ (j4 ^ j2)) ^ (j2 >> 5);
        return j3;
    }
}
