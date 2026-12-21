package L4;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class T9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static R9 f6118a;

    public static synchronized H9 a(AbstractC1412z9 abstractC1412z9) {
        try {
            if (f6118a == null) {
                f6118a = new R9(null);
            }
        } catch (Throwable th) {
            throw th;
        }
        return (H9) f6118a.b(abstractC1412z9);
    }

    public static synchronized H9 b(String str) {
        return a(AbstractC1412z9.d(str).c());
    }
}
