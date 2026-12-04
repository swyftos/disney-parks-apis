package M4;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class U9 {
    private static U9 a;

    private U9() {
    }

    public static synchronized U9 a() {
        try {
            if (a == null) {
                a = new U9();
            }
        } catch (Throwable th) {
            throw th;
        }
        return a;
    }
}
