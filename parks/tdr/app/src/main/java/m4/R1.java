package M4;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class R1 implements W5.c {
    static final R1 a = new R1();
    private static final W5.b b;
    private static final W5.b c;
    private static final W5.b d;

    static {
        W5.b.C0040b c0040bA = W5.b.a("logEventKey");
        G0 g0 = new G0();
        g0.a(1);
        b = c0040bA.b(g0.b()).a();
        W5.b.C0040b c0040bA2 = W5.b.a("eventCount");
        G0 g1 = new G0();
        g1.a(2);
        c = c0040bA2.b(g1.b()).a();
        W5.b.C0040b c0040bA3 = W5.b.a("inferenceDurationStats");
        G0 g2 = new G0();
        g2.a(3);
        d = c0040bA3.b(g2.b()).a();
    }

    private R1() {
    }

    @Override // W5.c
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        C0240b1 c0240b1 = (C0240b1) obj;
        W5.d dVar = (W5.d) obj2;
        dVar.a(b, c0240b1.a());
        dVar.a(c, c0240b1.c());
        dVar.a(d, c0240b1.b());
    }
}
