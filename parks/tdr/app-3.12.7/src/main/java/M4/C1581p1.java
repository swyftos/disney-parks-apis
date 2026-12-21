package M4;

import java.io.IOException;

/* JADX INFO: renamed from: M4.p1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C1581p1 implements T5.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final C1581p1 f8440a = new C1581p1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final T5.b f8441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final T5.b f8442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final T5.b f8443d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final T5.b f8444e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final T5.b f8445f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final T5.b f8446g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final T5.b f8447h;

    static {
        T5.b.C0126b c0126bA = T5.b.a("durationMs");
        C1509f c1509f = new C1509f();
        c1509f.a(1);
        f8441b = c0126bA.b(c1509f.b()).a();
        T5.b.C0126b c0126bA2 = T5.b.a("imageSource");
        C1509f c1509f2 = new C1509f();
        c1509f2.a(2);
        f8442c = c0126bA2.b(c1509f2.b()).a();
        T5.b.C0126b c0126bA3 = T5.b.a("imageFormat");
        C1509f c1509f3 = new C1509f();
        c1509f3.a(3);
        f8443d = c0126bA3.b(c1509f3.b()).a();
        T5.b.C0126b c0126bA4 = T5.b.a("imageByteSize");
        C1509f c1509f4 = new C1509f();
        c1509f4.a(4);
        f8444e = c0126bA4.b(c1509f4.b()).a();
        T5.b.C0126b c0126bA5 = T5.b.a("imageWidth");
        C1509f c1509f5 = new C1509f();
        c1509f5.a(5);
        f8445f = c0126bA5.b(c1509f5.b()).a();
        T5.b.C0126b c0126bA6 = T5.b.a("imageHeight");
        C1509f c1509f6 = new C1509f();
        c1509f6.a(6);
        f8446g = c0126bA6.b(c1509f6.b()).a();
        T5.b.C0126b c0126bA7 = T5.b.a("rotationDegrees");
        C1509f c1509f7 = new C1509f();
        c1509f7.a(7);
        f8447h = c0126bA7.b(c1509f7.b()).a();
    }

    private C1581p1() {
    }

    @Override // T5.c
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        A3 a10 = (A3) obj;
        T5.d dVar = (T5.d) obj2;
        dVar.e(f8441b, a10.g());
        dVar.e(f8442c, a10.b());
        dVar.e(f8443d, a10.a());
        dVar.e(f8444e, a10.c());
        dVar.e(f8445f, a10.e());
        dVar.e(f8446g, a10.d());
        dVar.e(f8447h, a10.f());
    }
}
