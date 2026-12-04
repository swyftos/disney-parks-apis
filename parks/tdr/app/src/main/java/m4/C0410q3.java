package M4;

import java.io.IOException;

/* JADX INFO: renamed from: M4.q3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0410q3 implements W5.c {
    static final C0410q3 a = new C0410q3();
    private static final W5.b b;
    private static final W5.b c;
    private static final W5.b d;
    private static final W5.b e;

    static {
        W5.b.C0040b c0040bA = W5.b.a("imageFormat");
        G0 g0 = new G0();
        g0.a(1);
        b = c0040bA.b(g0.b()).a();
        W5.b.C0040b c0040bA2 = W5.b.a("originalImageSize");
        G0 g1 = new G0();
        g1.a(2);
        c = c0040bA2.b(g1.b()).a();
        W5.b.C0040b c0040bA3 = W5.b.a("compressedImageSize");
        G0 g2 = new G0();
        g2.a(3);
        d = c0040bA3.b(g2.b()).a();
        W5.b.C0040b c0040bA4 = W5.b.a("isOdmlImage");
        G0 g3 = new G0();
        g3.a(4);
        e = c0040bA4.b(g3.b()).a();
    }

    private C0410q3() {
    }

    @Override // W5.c
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        A6 a9 = (A6) obj;
        W5.d dVar = (W5.d) obj2;
        dVar.a(b, a9.a());
        dVar.a(c, a9.b());
        dVar.a(d, null);
        dVar.a(e, null);
    }
}
