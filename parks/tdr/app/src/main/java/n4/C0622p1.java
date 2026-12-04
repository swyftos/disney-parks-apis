package N4;

import java.io.IOException;

/* JADX INFO: renamed from: N4.p1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0622p1 implements W5.c {
    static final C0622p1 a = new C0622p1();
    private static final W5.b b;
    private static final W5.b c;
    private static final W5.b d;
    private static final W5.b e;
    private static final W5.b f;
    private static final W5.b g;
    private static final W5.b h;

    static {
        W5.b.C0040b c0040bA = W5.b.a("durationMs");
        C0550f c0550f = new C0550f();
        c0550f.a(1);
        b = c0040bA.b(c0550f.b()).a();
        W5.b.C0040b c0040bA2 = W5.b.a("imageSource");
        C0550f c0550f2 = new C0550f();
        c0550f2.a(2);
        c = c0040bA2.b(c0550f2.b()).a();
        W5.b.C0040b c0040bA3 = W5.b.a("imageFormat");
        C0550f c0550f3 = new C0550f();
        c0550f3.a(3);
        d = c0040bA3.b(c0550f3.b()).a();
        W5.b.C0040b c0040bA4 = W5.b.a("imageByteSize");
        C0550f c0550f4 = new C0550f();
        c0550f4.a(4);
        e = c0040bA4.b(c0550f4.b()).a();
        W5.b.C0040b c0040bA5 = W5.b.a("imageWidth");
        C0550f c0550f5 = new C0550f();
        c0550f5.a(5);
        f = c0040bA5.b(c0550f5.b()).a();
        W5.b.C0040b c0040bA6 = W5.b.a("imageHeight");
        C0550f c0550f6 = new C0550f();
        c0550f6.a(6);
        g = c0040bA6.b(c0550f6.b()).a();
        W5.b.C0040b c0040bA7 = W5.b.a("rotationDegrees");
        C0550f c0550f7 = new C0550f();
        c0550f7.a(7);
        h = c0040bA7.b(c0550f7.b()).a();
    }

    private C0622p1() {
    }

    @Override // W5.c
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        A3 a3 = (A3) obj;
        W5.d dVar = (W5.d) obj2;
        dVar.a(b, a3.g());
        dVar.a(c, a3.b());
        dVar.a(d, a3.a());
        dVar.a(e, a3.c());
        dVar.a(f, a3.e());
        dVar.a(g, a3.d());
        dVar.a(h, a3.f());
    }
}
