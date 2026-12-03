package M4;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class B5 implements W5.c {
    static final B5 a = new B5();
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
    private static final W5.b l;
    private static final W5.b m;
    private static final W5.b n;
    private static final W5.b o;

    static {
        W5.b.C0040b c0040bA = W5.b.a("appId");
        G0 g0 = new G0();
        g0.a(1);
        b = c0040bA.b(g0.b()).a();
        W5.b.C0040b c0040bA2 = W5.b.a("appVersion");
        G0 g1 = new G0();
        g1.a(2);
        c = c0040bA2.b(g1.b()).a();
        W5.b.C0040b c0040bA3 = W5.b.a("firebaseProjectId");
        G0 g2 = new G0();
        g2.a(3);
        d = c0040bA3.b(g2.b()).a();
        W5.b.C0040b c0040bA4 = W5.b.a("mlSdkVersion");
        G0 g3 = new G0();
        g3.a(4);
        e = c0040bA4.b(g3.b()).a();
        W5.b.C0040b c0040bA5 = W5.b.a("tfliteSchemaVersion");
        G0 g4 = new G0();
        g4.a(5);
        f = c0040bA5.b(g4.b()).a();
        W5.b.C0040b c0040bA6 = W5.b.a("gcmSenderId");
        G0 g9 = new G0();
        g9.a(6);
        g = c0040bA6.b(g9.b()).a();
        W5.b.C0040b c0040bA7 = W5.b.a("apiKey");
        G0 g10 = new G0();
        g10.a(7);
        h = c0040bA7.b(g10.b()).a();
        W5.b.C0040b c0040bA8 = W5.b.a("languages");
        G0 g11 = new G0();
        g11.a(8);
        i = c0040bA8.b(g11.b()).a();
        W5.b.C0040b c0040bA9 = W5.b.a("mlSdkInstanceId");
        G0 g12 = new G0();
        g12.a(9);
        j = c0040bA9.b(g12.b()).a();
        W5.b.C0040b c0040bA10 = W5.b.a("isClearcutClient");
        G0 g13 = new G0();
        g13.a(10);
        k = c0040bA10.b(g13.b()).a();
        W5.b.C0040b c0040bA11 = W5.b.a("isStandaloneMlkit");
        G0 g14 = new G0();
        g14.a(11);
        l = c0040bA11.b(g14.b()).a();
        W5.b.C0040b c0040bA12 = W5.b.a("isJsonLogging");
        G0 g15 = new G0();
        g15.a(12);
        m = c0040bA12.b(g15.b()).a();
        W5.b.C0040b c0040bA13 = W5.b.a("buildLevel");
        G0 g16 = new G0();
        g16.a(13);
        n = c0040bA13.b(g16.b()).a();
        W5.b.C0040b c0040bA14 = W5.b.a("optionalModuleVersion");
        G0 g17 = new G0();
        g17.a(14);
        o = c0040bA14.b(g17.b()).a();
    }

    private B5() {
    }

    @Override // W5.c
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        U8 u9 = (U8) obj;
        W5.d dVar = (W5.d) obj2;
        dVar.a(b, u9.g());
        dVar.a(c, u9.h());
        dVar.a(d, null);
        dVar.a(e, u9.j());
        dVar.a(f, u9.k());
        dVar.a(g, null);
        dVar.a(h, null);
        dVar.a(i, u9.a());
        dVar.a(j, u9.i());
        dVar.a(k, u9.b());
        dVar.a(l, u9.d());
        dVar.a(m, u9.c());
        dVar.a(n, u9.e());
        dVar.a(o, u9.f());
    }
}
