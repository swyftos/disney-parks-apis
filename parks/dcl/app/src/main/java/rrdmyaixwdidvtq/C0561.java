package rrdmyaixwdidvtq;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ρττρρρρ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
public class C0561 {

    /* JADX INFO: renamed from: Е04150415Е0415ЕЕ, reason: contains not printable characters */
    public static long f3978041504150415 = -5547906869786170819L;

    /* JADX INFO: renamed from: Е0415Е04150415ЕЕ, reason: contains not printable characters */
    public static long f3979041504150415 = 2;

    /* JADX INFO: renamed from: ЕЕ041504150415ЕЕ, reason: contains not printable characters */
    public static Object f3980041504150415 = new Object();

    /* JADX INFO: renamed from: ЕЕ0415Е0415ЕЕ, reason: contains not printable characters */
    public static long f398104150415 = -3693884459871390448L;

    /* JADX INFO: renamed from: ЕЕЕ04150415ЕЕ, reason: contains not printable characters */
    public static boolean f398204150415 = false;

    /* JADX INFO: renamed from: Е0415Е04150415Е0415, reason: contains not printable characters */
    public static int m105020415041504150415() {
        if (!f398204150415) {
            synchronized (f3980041504150415) {
                try {
                    if (!f398204150415) {
                        for (long j = 0; j < 10; j++) {
                            f3979041504150415 = m10503041504150415();
                        }
                        f398204150415 = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return (int) f3979041504150415;
    }

    /* JADX INFO: renamed from: ЕЕЕ04150415Е0415, reason: contains not printable characters */
    public static long m10503041504150415() {
        long j = f398104150415;
        long j2 = f3978041504150415;
        long j3 = j2 + j;
        f398104150415 = j2;
        long j4 = j ^ (j << 23);
        f3978041504150415 = ((j4 >> 18) ^ (j4 ^ j2)) ^ (j2 >> 5);
        return j3;
    }
}
