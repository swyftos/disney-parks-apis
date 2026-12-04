package M4;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class T9 {
    private static R9 a;

    public static synchronized H9 a(AbstractC0514z9 abstractC0514z9) {
        try {
            if (a == null) {
                a = new R9(null);
            }
        } catch (Throwable th) {
            throw th;
        }
        return (H9) a.b(abstractC0514z9);
    }

    public static synchronized H9 b(String str) {
        return a(AbstractC0514z9.d(str).c());
    }
}
