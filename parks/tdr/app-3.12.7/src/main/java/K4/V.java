package K4;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static U f4524a;

    public static synchronized M a(I i10) {
        try {
            if (f4524a == null) {
                f4524a = new U(null);
            }
        } catch (Throwable th) {
            throw th;
        }
        return (M) f4524a.b(i10);
    }

    public static synchronized M b(String str) {
        return a(I.d("common").c());
    }
}
