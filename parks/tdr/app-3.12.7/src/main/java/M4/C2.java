package M4;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2 implements T5.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final C2 f7649a = new C2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final T5.b f7650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final T5.b f7651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final T5.b f7652d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final T5.b f7653e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final T5.b f7654f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final T5.b f7655g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final T5.b f7656h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final T5.b f7657i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final T5.b f7658j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final T5.b f7659k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final T5.b f7660l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final T5.b f7661m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final T5.b f7662n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final T5.b f7663o;

    static {
        T5.b.C0126b c0126bA = T5.b.a("appId");
        C1509f c1509f = new C1509f();
        c1509f.a(1);
        f7650b = c0126bA.b(c1509f.b()).a();
        T5.b.C0126b c0126bA2 = T5.b.a("appVersion");
        C1509f c1509f2 = new C1509f();
        c1509f2.a(2);
        f7651c = c0126bA2.b(c1509f2.b()).a();
        T5.b.C0126b c0126bA3 = T5.b.a("firebaseProjectId");
        C1509f c1509f3 = new C1509f();
        c1509f3.a(3);
        f7652d = c0126bA3.b(c1509f3.b()).a();
        T5.b.C0126b c0126bA4 = T5.b.a("mlSdkVersion");
        C1509f c1509f4 = new C1509f();
        c1509f4.a(4);
        f7653e = c0126bA4.b(c1509f4.b()).a();
        T5.b.C0126b c0126bA5 = T5.b.a("tfliteSchemaVersion");
        C1509f c1509f5 = new C1509f();
        c1509f5.a(5);
        f7654f = c0126bA5.b(c1509f5.b()).a();
        T5.b.C0126b c0126bA6 = T5.b.a("gcmSenderId");
        C1509f c1509f6 = new C1509f();
        c1509f6.a(6);
        f7655g = c0126bA6.b(c1509f6.b()).a();
        T5.b.C0126b c0126bA7 = T5.b.a("apiKey");
        C1509f c1509f7 = new C1509f();
        c1509f7.a(7);
        f7656h = c0126bA7.b(c1509f7.b()).a();
        T5.b.C0126b c0126bA8 = T5.b.a("languages");
        C1509f c1509f8 = new C1509f();
        c1509f8.a(8);
        f7657i = c0126bA8.b(c1509f8.b()).a();
        T5.b.C0126b c0126bA9 = T5.b.a("mlSdkInstanceId");
        C1509f c1509f9 = new C1509f();
        c1509f9.a(9);
        f7658j = c0126bA9.b(c1509f9.b()).a();
        T5.b.C0126b c0126bA10 = T5.b.a("isClearcutClient");
        C1509f c1509f10 = new C1509f();
        c1509f10.a(10);
        f7659k = c0126bA10.b(c1509f10.b()).a();
        T5.b.C0126b c0126bA11 = T5.b.a("isStandaloneMlkit");
        C1509f c1509f11 = new C1509f();
        c1509f11.a(11);
        f7660l = c0126bA11.b(c1509f11.b()).a();
        T5.b.C0126b c0126bA12 = T5.b.a("isJsonLogging");
        C1509f c1509f12 = new C1509f();
        c1509f12.a(12);
        f7661m = c0126bA12.b(c1509f12.b()).a();
        T5.b.C0126b c0126bA13 = T5.b.a("buildLevel");
        C1509f c1509f13 = new C1509f();
        c1509f13.a(13);
        f7662n = c0126bA13.b(c1509f13.b()).a();
        T5.b.C0126b c0126bA14 = T5.b.a("optionalModuleVersion");
        C1509f c1509f14 = new C1509f();
        c1509f14.a(14);
        f7663o = c0126bA14.b(c1509f14.b()).a();
    }

    private C2() {
    }

    @Override // T5.c
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        N4 n10 = (N4) obj;
        T5.d dVar = (T5.d) obj2;
        dVar.e(f7650b, n10.g());
        dVar.e(f7651c, n10.h());
        dVar.e(f7652d, null);
        dVar.e(f7653e, n10.j());
        dVar.e(f7654f, n10.k());
        dVar.e(f7655g, null);
        dVar.e(f7656h, null);
        dVar.e(f7657i, n10.a());
        dVar.e(f7658j, n10.i());
        dVar.e(f7659k, n10.b());
        dVar.e(f7660l, n10.d());
        dVar.e(f7661m, n10.c());
        dVar.e(f7662n, n10.e());
        dVar.e(f7663o, n10.f());
    }
}
