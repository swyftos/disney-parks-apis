package N4;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C2 implements W5.c {
    static final C2 a = new C2();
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
        C0550f c0550f = new C0550f();
        c0550f.a(1);
        b = c0040bA.b(c0550f.b()).a();
        W5.b.C0040b c0040bA2 = W5.b.a("appVersion");
        C0550f c0550f2 = new C0550f();
        c0550f2.a(2);
        c = c0040bA2.b(c0550f2.b()).a();
        W5.b.C0040b c0040bA3 = W5.b.a("firebaseProjectId");
        C0550f c0550f3 = new C0550f();
        c0550f3.a(3);
        d = c0040bA3.b(c0550f3.b()).a();
        W5.b.C0040b c0040bA4 = W5.b.a("mlSdkVersion");
        C0550f c0550f4 = new C0550f();
        c0550f4.a(4);
        e = c0040bA4.b(c0550f4.b()).a();
        W5.b.C0040b c0040bA5 = W5.b.a("tfliteSchemaVersion");
        C0550f c0550f5 = new C0550f();
        c0550f5.a(5);
        f = c0040bA5.b(c0550f5.b()).a();
        W5.b.C0040b c0040bA6 = W5.b.a("gcmSenderId");
        C0550f c0550f6 = new C0550f();
        c0550f6.a(6);
        g = c0040bA6.b(c0550f6.b()).a();
        W5.b.C0040b c0040bA7 = W5.b.a("apiKey");
        C0550f c0550f7 = new C0550f();
        c0550f7.a(7);
        h = c0040bA7.b(c0550f7.b()).a();
        W5.b.C0040b c0040bA8 = W5.b.a("languages");
        C0550f c0550f8 = new C0550f();
        c0550f8.a(8);
        i = c0040bA8.b(c0550f8.b()).a();
        W5.b.C0040b c0040bA9 = W5.b.a("mlSdkInstanceId");
        C0550f c0550f9 = new C0550f();
        c0550f9.a(9);
        j = c0040bA9.b(c0550f9.b()).a();
        W5.b.C0040b c0040bA10 = W5.b.a("isClearcutClient");
        C0550f c0550f10 = new C0550f();
        c0550f10.a(10);
        k = c0040bA10.b(c0550f10.b()).a();
        W5.b.C0040b c0040bA11 = W5.b.a("isStandaloneMlkit");
        C0550f c0550f11 = new C0550f();
        c0550f11.a(11);
        l = c0040bA11.b(c0550f11.b()).a();
        W5.b.C0040b c0040bA12 = W5.b.a("isJsonLogging");
        C0550f c0550f12 = new C0550f();
        c0550f12.a(12);
        m = c0040bA12.b(c0550f12.b()).a();
        W5.b.C0040b c0040bA13 = W5.b.a("buildLevel");
        C0550f c0550f13 = new C0550f();
        c0550f13.a(13);
        n = c0040bA13.b(c0550f13.b()).a();
        W5.b.C0040b c0040bA14 = W5.b.a("optionalModuleVersion");
        C0550f c0550f14 = new C0550f();
        c0550f14.a(14);
        o = c0040bA14.b(c0550f14.b()).a();
    }

    private C2() {
    }

    @Override // W5.c
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        N4 n4 = (N4) obj;
        W5.d dVar = (W5.d) obj2;
        dVar.a(b, n4.g());
        dVar.a(c, n4.h());
        dVar.a(d, null);
        dVar.a(e, n4.j());
        dVar.a(f, n4.k());
        dVar.a(g, null);
        dVar.a(h, null);
        dVar.a(i, n4.a());
        dVar.a(j, n4.i());
        dVar.a(k, n4.b());
        dVar.a(l, n4.d());
        dVar.a(m, n4.c());
        dVar.a(n, n4.e());
        dVar.a(o, n4.f());
    }
}
