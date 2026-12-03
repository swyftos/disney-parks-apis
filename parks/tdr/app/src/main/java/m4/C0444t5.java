package M4;

import java.io.IOException;

/* JADX INFO: renamed from: M4.t5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0444t5 implements W5.c {
    static final C0444t5 a = new C0444t5();
    private static final W5.b b;
    private static final W5.b c;
    private static final W5.b d;
    private static final W5.b e;
    private static final W5.b f;

    static {
        W5.b.C0040b c0040bA = W5.b.a("xMin");
        G0 g0 = new G0();
        g0.a(1);
        b = c0040bA.b(g0.b()).a();
        W5.b.C0040b c0040bA2 = W5.b.a("yMin");
        G0 g1 = new G0();
        g1.a(2);
        c = c0040bA2.b(g1.b()).a();
        W5.b.C0040b c0040bA3 = W5.b.a("xMax");
        G0 g2 = new G0();
        g2.a(3);
        d = c0040bA3.b(g2.b()).a();
        W5.b.C0040b c0040bA4 = W5.b.a("yMax");
        G0 g3 = new G0();
        g3.a(4);
        e = c0040bA4.b(g3.b()).a();
        W5.b.C0040b c0040bA5 = W5.b.a("confidenceScore");
        G0 g4 = new G0();
        g4.a(5);
        f = c0040bA5.b(g4.b()).a();
    }

    private C0444t5() {
    }

    @Override // W5.c
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        I8 i9 = (I8) obj;
        W5.d dVar = (W5.d) obj2;
        dVar.a(b, i9.c());
        dVar.a(c, i9.e());
        dVar.a(d, i9.b());
        dVar.a(e, i9.d());
        dVar.a(f, i9.a());
    }
}
