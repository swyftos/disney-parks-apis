package p000;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.σύσσσσσ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0420 {

    /* JADX INFO: renamed from: ѭ046D046Dѭѭѭѭ, reason: contains not printable characters */
    public static long f1402046D046D = 1;

    /* JADX INFO: renamed from: ѭ046Dѭѭѭѭѭ, reason: contains not printable characters */
    public static long f1403046D = -6344605468703100814L;

    /* JADX INFO: renamed from: ѭѭ046Dѭѭѭѭ, reason: contains not printable characters */
    public static boolean f1404046D = false;

    /* JADX INFO: renamed from: ѭѭѭ046Dѭѭѭ, reason: contains not printable characters */
    public static Object f1405046D = new Object();

    /* JADX INFO: renamed from: ѭ046D046Dѭѭѭ046D, reason: contains not printable characters */
    public static long m1521046D046D046D() {
        long j = f1403046D - 7046029254386353131L;
        f1403046D = j;
        long j2 = (j ^ (j >> 30)) * (-4658895280553007687L);
        long j3 = (j2 ^ (j2 >> 27)) * (-7723592293110705685L);
        return j3 ^ (j3 >> 31);
    }

    /* JADX INFO: renamed from: ѭѭѭ046Dѭѭ046D, reason: contains not printable characters */
    public static int m1522046D046D() {
        if (!f1404046D) {
            synchronized (f1405046D) {
                if (!f1404046D) {
                    for (long j = 0; j < 10; j++) {
                        f1402046D046D = m1521046D046D046D();
                    }
                    f1404046D = true;
                }
            }
        }
        return (int) f1402046D046D;
    }
}
