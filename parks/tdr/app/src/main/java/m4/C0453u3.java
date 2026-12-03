package M4;

import java.io.IOException;

/* JADX INFO: renamed from: M4.u3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0453u3 implements W5.c {
    static final C0453u3 a = new C0453u3();
    private static final W5.b b;
    private static final W5.b c;
    private static final W5.b d;
    private static final W5.b e;
    private static final W5.b f;
    private static final W5.b g;
    private static final W5.b h;
    private static final W5.b i;
    private static final W5.b j;
    private static final W5.b k;

    static {
        W5.b.C0040b c0040bA = W5.b.a("durationMs");
        G0 g0 = new G0();
        g0.a(1);
        b = c0040bA.b(g0.b()).a();
        W5.b.C0040b c0040bA2 = W5.b.a("errorCode");
        G0 g1 = new G0();
        g1.a(2);
        c = c0040bA2.b(g1.b()).a();
        W5.b.C0040b c0040bA3 = W5.b.a("isColdCall");
        G0 g2 = new G0();
        g2.a(3);
        d = c0040bA3.b(g2.b()).a();
        W5.b.C0040b c0040bA4 = W5.b.a("autoManageModelOnBackground");
        G0 g3 = new G0();
        g3.a(4);
        e = c0040bA4.b(g3.b()).a();
        W5.b.C0040b c0040bA5 = W5.b.a("autoManageModelOnLowMemory");
        G0 g4 = new G0();
        g4.a(5);
        f = c0040bA5.b(g4.b()).a();
        W5.b.C0040b c0040bA6 = W5.b.a("isNnApiEnabled");
        G0 g9 = new G0();
        g9.a(6);
        g = c0040bA6.b(g9.b()).a();
        W5.b.C0040b c0040bA7 = W5.b.a("eventsCount");
        G0 g10 = new G0();
        g10.a(7);
        h = c0040bA7.b(g10.b()).a();
        W5.b.C0040b c0040bA8 = W5.b.a("otherErrors");
        G0 g11 = new G0();
        g11.a(8);
        i = c0040bA8.b(g11.b()).a();
        W5.b.C0040b c0040bA9 = W5.b.a("remoteConfigValueForAcceleration");
        G0 g12 = new G0();
        g12.a(9);
        j = c0040bA9.b(g12.b()).a();
        W5.b.C0040b c0040bA10 = W5.b.a("isAccelerated");
        G0 g13 = new G0();
        g13.a(10);
        k = c0040bA10.b(g13.b()).a();
    }

    private C0453u3() {
    }

    @Override // W5.c
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        G6 g9 = (G6) obj;
        W5.d dVar = (W5.d) obj2;
        dVar.a(b, g9.e());
        dVar.a(c, g9.a());
        dVar.a(d, g9.d());
        dVar.a(e, g9.b());
        dVar.a(f, g9.c());
        dVar.a(g, null);
        dVar.a(h, null);
        dVar.a(i, null);
        dVar.a(j, null);
        dVar.a(k, null);
    }
}
