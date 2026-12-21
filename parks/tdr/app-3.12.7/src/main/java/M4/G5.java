package M4;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class G5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static F5 f7927a;

    public static synchronized C1640x5 a(AbstractC1605s5 abstractC1605s5) {
        try {
            if (f7927a == null) {
                f7927a = new F5(null);
            }
        } catch (Throwable th) {
            throw th;
        }
        return (C1640x5) f7927a.b(abstractC1605s5);
    }

    public static synchronized C1640x5 b(String str) {
        return a(AbstractC1605s5.d("vision-common").c());
    }
}
