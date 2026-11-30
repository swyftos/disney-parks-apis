package p000;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.σσύσσσσ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0419 {

    /* JADX INFO: renamed from: ѭ046D046D046Dѭѭѭ, reason: contains not printable characters */
    public static boolean f1397046D046D046D = false;

    /* JADX INFO: renamed from: ѭ046Dѭ046Dѭѭѭ, reason: contains not printable characters */
    public static long f1398046D046D = -4325732952699777242L;

    /* JADX INFO: renamed from: ѭ046Dѭѭ046Dѭѭ, reason: contains not printable characters */
    public static Object f1399046D046D = new Object();

    /* JADX INFO: renamed from: ѭѭ046D046Dѭѭѭ, reason: contains not printable characters */
    public static long f1400046D046D = -7697462988986379955L;

    /* JADX INFO: renamed from: ѭѭѭѭ046Dѭѭ, reason: contains not printable characters */
    public static long f1401046D = 2;

    /* JADX INFO: renamed from: ѭ046D046D046Dѭѭ046D, reason: contains not printable characters */
    public static long m1518046D046D046D046D(long j, int i) {
        return (j >> (64 - i)) | (j << i);
    }

    /* JADX INFO: renamed from: ѭ046Dѭ046Dѭѭ046D, reason: contains not printable characters */
    public static long m1519046D046D046D() {
        long j = f1398046D046D;
        long j2 = f1400046D046D;
        long j3 = j + j2;
        long j4 = j2 ^ j;
        f1398046D046D = (m1518046D046D046D046D(j, 55) ^ j4) ^ (j4 << 14);
        f1400046D046D = m1518046D046D046D046D(j4, 36);
        return j3;
    }

    /* JADX INFO: renamed from: ѭѭ046D046Dѭѭ046D, reason: contains not printable characters */
    public static int m1520046D046D046D() {
        if (!f1397046D046D046D) {
            synchronized (f1399046D046D) {
                if (!f1397046D046D046D) {
                    for (long j = 0; j < 10; j++) {
                        f1401046D = m1519046D046D046D();
                    }
                    f1397046D046D046D = true;
                }
            }
        }
        return (int) f1401046D;
    }
}
