package L4;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class V {
    private static U a;

    public static synchronized M a(I i) {
        try {
            if (a == null) {
                a = new U(null);
            }
        } catch (Throwable th) {
            throw th;
        }
        return (M) a.b(i);
    }

    public static synchronized M b(String str) {
        return a(I.d("common").c());
    }
}
