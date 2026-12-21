package K4;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static X f4526a;

    private X() {
    }

    public static synchronized X a() {
        try {
            if (f4526a == null) {
                f4526a = new X();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f4526a;
    }

    public static void b() {
        W.a();
    }
}
