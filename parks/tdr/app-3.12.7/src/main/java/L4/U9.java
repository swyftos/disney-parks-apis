package L4;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class U9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static U9 f6141a;

    private U9() {
    }

    public static synchronized U9 a() {
        try {
            if (f6141a == null) {
                f6141a = new U9();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f6141a;
    }
}
