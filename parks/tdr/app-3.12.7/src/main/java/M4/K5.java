package M4;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class K5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static K5 f7996a;

    private K5() {
    }

    public static synchronized K5 a() {
        try {
            if (f7996a == null) {
                f7996a = new K5();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f7996a;
    }

    public static final boolean b() {
        return J5.a("mlkit-dev-profiling");
    }
}
