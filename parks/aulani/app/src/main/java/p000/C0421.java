package p000;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.σύύσσσσ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0421 {

    /* JADX INFO: renamed from: ѭ046D046Dѭ046Dѭѭ, reason: contains not printable characters */
    public static long f1406046D046D046D = 4554706306966622878L;

    /* JADX INFO: renamed from: ѭ046Dѭ046D046Dѭѭ, reason: contains not printable characters */
    public static long f1407046D046D046D = 2;

    /* JADX INFO: renamed from: ѭѭ046D046D046Dѭѭ, reason: contains not printable characters */
    public static Object f1408046D046D046D = new Object();

    /* JADX INFO: renamed from: ѭѭ046Dѭ046Dѭѭ, reason: contains not printable characters */
    public static long f1409046D046D = -5409188198366705402L;

    /* JADX INFO: renamed from: ѭѭѭ046D046Dѭѭ, reason: contains not printable characters */
    public static boolean f1410046D046D = false;

    /* JADX INFO: renamed from: ѭ046Dѭ046D046Dѭ046D, reason: contains not printable characters */
    public static int m1523046D046D046D046D() {
        if (!f1410046D046D) {
            synchronized (f1408046D046D046D) {
                if (!f1410046D046D) {
                    for (long j = 0; j < 10; j++) {
                        f1407046D046D046D = m1524046D046D046D();
                    }
                    f1410046D046D = true;
                }
            }
        }
        return (int) f1407046D046D046D;
    }

    /* JADX INFO: renamed from: ѭѭѭ046D046Dѭ046D, reason: contains not printable characters */
    public static long m1524046D046D046D() {
        long j = f1409046D046D;
        long j2 = f1406046D046D046D;
        long j3 = j2 + j;
        f1409046D046D = j2;
        long j4 = j ^ (j << 23);
        f1406046D046D046D = ((j4 >> 18) ^ (j4 ^ j2)) ^ (j2 >> 5);
        return j3;
    }
}
