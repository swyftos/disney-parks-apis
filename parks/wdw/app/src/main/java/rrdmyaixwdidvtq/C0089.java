package rrdmyaixwdidvtq;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ρττρρρρ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes10.dex */
public class C0089 {

    /* JADX INFO: renamed from: Е04150415Е0415ЕЕ, reason: contains not printable characters */
    public static long f196041504150415 = -5547906869786170819L;

    /* JADX INFO: renamed from: Е0415Е04150415ЕЕ, reason: contains not printable characters */
    public static long f197041504150415 = 2;

    /* JADX INFO: renamed from: ЕЕ041504150415ЕЕ, reason: contains not printable characters */
    public static Object f198041504150415 = new Object();

    /* JADX INFO: renamed from: ЕЕ0415Е0415ЕЕ, reason: contains not printable characters */
    public static long f19904150415 = -3693884459871390448L;

    /* JADX INFO: renamed from: ЕЕЕ04150415ЕЕ, reason: contains not printable characters */
    public static boolean f20004150415 = false;

    /* JADX INFO: renamed from: Е0415Е04150415Е0415, reason: contains not printable characters */
    public static int m4010415041504150415() {
        if (!f20004150415) {
            synchronized (f198041504150415) {
                try {
                    if (!f20004150415) {
                        for (long j = 0; j < 10; j++) {
                            f197041504150415 = m402041504150415();
                        }
                        f20004150415 = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return (int) f197041504150415;
    }

    /* JADX INFO: renamed from: ЕЕЕ04150415Е0415, reason: contains not printable characters */
    public static long m402041504150415() {
        long j = f19904150415;
        long j2 = f196041504150415;
        long j3 = j2 + j;
        f19904150415 = j2;
        long j4 = j ^ (j << 23);
        f196041504150415 = ((j4 >> 18) ^ (j4 ^ j2)) ^ (j2 >> 5);
        return j3;
    }
}
