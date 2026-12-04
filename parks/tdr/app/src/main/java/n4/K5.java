package N4;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class K5 {
    private static K5 a;

    private K5() {
    }

    public static synchronized K5 a() {
        try {
            if (a == null) {
                a = new K5();
            }
        } catch (Throwable th) {
            throw th;
        }
        return a;
    }

    public static final boolean b() {
        return J5.a("mlkit-dev-profiling");
    }
}
