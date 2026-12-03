package M4;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class E2 implements W5.c {
    static final E2 a = new E2();
    private static final W5.b b;

    static {
        W5.b.C0040b c0040bA = W5.b.a("format");
        G0 g0 = new G0();
        g0.a(1);
        b = c0040bA.b(g0.b()).a();
    }

    private E2() {
    }

    @Override // W5.c
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        ((W5.d) obj2).a(b, ((C0416q9) obj).a());
    }
}
