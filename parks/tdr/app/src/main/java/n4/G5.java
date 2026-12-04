package N4;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class G5 {
    private static F5 a;

    public static synchronized C0681x5 a(AbstractC0646s5 abstractC0646s5) {
        try {
            if (a == null) {
                a = new F5(null);
            }
        } catch (Throwable th) {
            throw th;
        }
        return (C0681x5) a.b(abstractC0646s5);
    }

    public static synchronized C0681x5 b(String str) {
        return a(AbstractC0646s5.d("vision-common").c());
    }
}
