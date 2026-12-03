package M4;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class S1 implements W5.c {
    static final S1 a = new S1();
    private static final W5.b b;
    private static final W5.b c;
    private static final W5.b d;
    private static final W5.b e;
    private static final W5.b f;
    private static final W5.b g;
    private static final W5.b h;

    static {
        W5.b.C0040b c0040bA = W5.b.a("errorCode");
        G0 g0 = new G0();
        g0.a(1);
        b = c0040bA.b(g0.b()).a();
        W5.b.C0040b c0040bA2 = W5.b.a("hasResult");
        G0 g1 = new G0();
        g1.a(2);
        c = c0040bA2.b(g1.b()).a();
        W5.b.C0040b c0040bA3 = W5.b.a("isColdCall");
        G0 g2 = new G0();
        g2.a(3);
        d = c0040bA3.b(g2.b()).a();
        W5.b.C0040b c0040bA4 = W5.b.a("imageInfo");
        G0 g3 = new G0();
        g3.a(4);
        e = c0040bA4.b(g3.b()).a();
        W5.b.C0040b c0040bA5 = W5.b.a("options");
        G0 g4 = new G0();
        g4.a(5);
        f = c0040bA5.b(g4.b()).a();
        W5.b.C0040b c0040bA6 = W5.b.a("detectedBarcodeFormats");
        G0 g9 = new G0();
        g9.a(6);
        g = c0040bA6.b(g9.b()).a();
        W5.b.C0040b c0040bA7 = W5.b.a("detectedBarcodeValueTypes");
        G0 g10 = new G0();
        g10.a(7);
        h = c0040bA7.b(g10.b()).a();
    }

    private S1() {
    }

    @Override // W5.c
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        Z0 z0 = (Z0) obj;
        W5.d dVar = (W5.d) obj2;
        dVar.a(b, z0.c());
        dVar.a(c, null);
        dVar.a(d, z0.e());
        dVar.a(e, null);
        dVar.a(f, z0.d());
        dVar.a(g, z0.a());
        dVar.a(h, z0.b());
    }
}
