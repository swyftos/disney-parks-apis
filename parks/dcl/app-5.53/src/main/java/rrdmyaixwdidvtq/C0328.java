package rrdmyaixwdidvtq;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ρττρρρρ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class C0328 {

    /* JADX INFO: renamed from: Е04150415Е0415ЕЕ, reason: contains not printable characters */
    public static long f1315041504150415 = -5547906869786170819L;

    /* JADX INFO: renamed from: Е0415Е04150415ЕЕ, reason: contains not printable characters */
    public static long f1316041504150415 = 2;

    /* JADX INFO: renamed from: ЕЕ041504150415ЕЕ, reason: contains not printable characters */
    public static Object f1317041504150415 = new Object();

    /* JADX INFO: renamed from: ЕЕ0415Е0415ЕЕ, reason: contains not printable characters */
    public static long f131804150415 = -3693884459871390448L;

    /* JADX INFO: renamed from: ЕЕЕ04150415ЕЕ, reason: contains not printable characters */
    public static boolean f131904150415 = false;

    /* JADX INFO: renamed from: Е0415Е04150415Е0415, reason: contains not printable characters */
    public static int m31720415041504150415() {
        if (!f131904150415) {
            synchronized (f1317041504150415) {
                try {
                    if (!f131904150415) {
                        for (long j = 0; j < 10; j++) {
                            f1316041504150415 = m3173041504150415();
                        }
                        f131904150415 = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return (int) f1316041504150415;
    }

    /* JADX INFO: renamed from: ЕЕЕ04150415Е0415, reason: contains not printable characters */
    public static long m3173041504150415() {
        long j = f131804150415;
        long j2 = f1315041504150415;
        long j3 = j2 + j;
        f131804150415 = j2;
        long j4 = j ^ (j << 23);
        f1315041504150415 = ((j4 >> 18) ^ (j4 ^ j2)) ^ (j2 >> 5);
        return j3;
    }
}
