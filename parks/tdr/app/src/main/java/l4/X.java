package L4;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class X {
    private static X a;

    private X() {
    }

    public static synchronized X a() {
        try {
            if (a == null) {
                a = new X();
            }
        } catch (Throwable th) {
            throw th;
        }
        return a;
    }

    public static void b() {
        W.a();
    }
}
