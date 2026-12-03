package M4;

import java.io.IOException;

/* JADX INFO: renamed from: M4.k3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0344k3 implements W5.c {
    static final C0344k3 a = new C0344k3();
    private static final W5.b b;
    private static final W5.b c;
    private static final W5.b d;
    private static final W5.b e;
    private static final W5.b f;
    private static final W5.b g;

    static {
        W5.b.C0040b c0040bA = W5.b.a("maxMs");
        G0 g0 = new G0();
        g0.a(1);
        b = c0040bA.b(g0.b()).a();
        W5.b.C0040b c0040bA2 = W5.b.a("minMs");
        G0 g1 = new G0();
        g1.a(2);
        c = c0040bA2.b(g1.b()).a();
        W5.b.C0040b c0040bA3 = W5.b.a("avgMs");
        G0 g2 = new G0();
        g2.a(3);
        d = c0040bA3.b(g2.b()).a();
        W5.b.C0040b c0040bA4 = W5.b.a("firstQuartileMs");
        G0 g3 = new G0();
        g3.a(4);
        e = c0040bA4.b(g3.b()).a();
        W5.b.C0040b c0040bA5 = W5.b.a("medianMs");
        G0 g4 = new G0();
        g4.a(5);
        f = c0040bA5.b(g4.b()).a();
        W5.b.C0040b c0040bA6 = W5.b.a("thirdQuartileMs");
        G0 g9 = new G0();
        g9.a(6);
        g = c0040bA6.b(g9.b()).a();
    }

    private C0344k3() {
    }

    @Override // W5.c
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        C0445t6 c0445t6 = (C0445t6) obj;
        W5.d dVar = (W5.d) obj2;
        dVar.a(b, c0445t6.c());
        dVar.a(c, c0445t6.e());
        dVar.a(d, c0445t6.a());
        dVar.a(e, c0445t6.b());
        dVar.a(f, c0445t6.d());
        dVar.a(g, c0445t6.f());
    }
}
