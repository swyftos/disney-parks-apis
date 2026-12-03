package M4;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class Q3 implements W5.c {
    static final Q3 a = new Q3();
    private static final W5.b b;
    private static final W5.b c;
    private static final W5.b d;
    private static final W5.b e;
    private static final W5.b f;

    static {
        W5.b.C0040b c0040bA = W5.b.a("inferenceCommonLogEvent");
        G0 g0 = new G0();
        g0.a(1);
        b = c0040bA.b(g0.b()).a();
        W5.b.C0040b c0040bA2 = W5.b.a("options");
        G0 g1 = new G0();
        g1.a(2);
        c = c0040bA2.b(g1.b()).a();
        W5.b.C0040b c0040bA3 = W5.b.a("detectedBarcodeFormats");
        G0 g2 = new G0();
        g2.a(3);
        d = c0040bA3.b(g2.b()).a();
        W5.b.C0040b c0040bA4 = W5.b.a("detectedBarcodeValueTypes");
        G0 g3 = new G0();
        g3.a(4);
        e = c0040bA4.b(g3.b()).a();
        W5.b.C0040b c0040bA5 = W5.b.a("imageInfo");
        G0 g4 = new G0();
        g4.a(5);
        f = c0040bA5.b(g4.b()).a();
    }

    private Q3() {
    }

    @Override // W5.c
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        C0326i7 c0326i7 = (C0326i7) obj;
        W5.d dVar = (W5.d) obj2;
        dVar.a(b, c0326i7.d());
        dVar.a(c, c0326i7.e());
        dVar.a(d, c0326i7.a());
        dVar.a(e, c0326i7.b());
        dVar.a(f, c0326i7.c());
    }
}
