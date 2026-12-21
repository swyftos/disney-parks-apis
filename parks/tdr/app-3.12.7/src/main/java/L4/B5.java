package L4;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class B5 implements T5.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final B5 f5372a = new B5();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final T5.b f5373b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final T5.b f5374c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final T5.b f5375d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final T5.b f5376e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final T5.b f5377f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final T5.b f5378g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final T5.b f5379h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final T5.b f5380i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final T5.b f5381j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final T5.b f5382k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final T5.b f5383l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final T5.b f5384m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final T5.b f5385n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final T5.b f5386o;

    static {
        T5.b.C0126b c0126bA = T5.b.a("appId");
        G0 g10 = new G0();
        g10.a(1);
        f5373b = c0126bA.b(g10.b()).a();
        T5.b.C0126b c0126bA2 = T5.b.a("appVersion");
        G0 g11 = new G0();
        g11.a(2);
        f5374c = c0126bA2.b(g11.b()).a();
        T5.b.C0126b c0126bA3 = T5.b.a("firebaseProjectId");
        G0 g12 = new G0();
        g12.a(3);
        f5375d = c0126bA3.b(g12.b()).a();
        T5.b.C0126b c0126bA4 = T5.b.a("mlSdkVersion");
        G0 g13 = new G0();
        g13.a(4);
        f5376e = c0126bA4.b(g13.b()).a();
        T5.b.C0126b c0126bA5 = T5.b.a("tfliteSchemaVersion");
        G0 g14 = new G0();
        g14.a(5);
        f5377f = c0126bA5.b(g14.b()).a();
        T5.b.C0126b c0126bA6 = T5.b.a("gcmSenderId");
        G0 g15 = new G0();
        g15.a(6);
        f5378g = c0126bA6.b(g15.b()).a();
        T5.b.C0126b c0126bA7 = T5.b.a("apiKey");
        G0 g16 = new G0();
        g16.a(7);
        f5379h = c0126bA7.b(g16.b()).a();
        T5.b.C0126b c0126bA8 = T5.b.a("languages");
        G0 g17 = new G0();
        g17.a(8);
        f5380i = c0126bA8.b(g17.b()).a();
        T5.b.C0126b c0126bA9 = T5.b.a("mlSdkInstanceId");
        G0 g18 = new G0();
        g18.a(9);
        f5381j = c0126bA9.b(g18.b()).a();
        T5.b.C0126b c0126bA10 = T5.b.a("isClearcutClient");
        G0 g19 = new G0();
        g19.a(10);
        f5382k = c0126bA10.b(g19.b()).a();
        T5.b.C0126b c0126bA11 = T5.b.a("isStandaloneMlkit");
        G0 g20 = new G0();
        g20.a(11);
        f5383l = c0126bA11.b(g20.b()).a();
        T5.b.C0126b c0126bA12 = T5.b.a("isJsonLogging");
        G0 g21 = new G0();
        g21.a(12);
        f5384m = c0126bA12.b(g21.b()).a();
        T5.b.C0126b c0126bA13 = T5.b.a("buildLevel");
        G0 g22 = new G0();
        g22.a(13);
        f5385n = c0126bA13.b(g22.b()).a();
        T5.b.C0126b c0126bA14 = T5.b.a("optionalModuleVersion");
        G0 g23 = new G0();
        g23.a(14);
        f5386o = c0126bA14.b(g23.b()).a();
    }

    private B5() {
    }

    @Override // T5.c
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        U8 u10 = (U8) obj;
        T5.d dVar = (T5.d) obj2;
        dVar.e(f5373b, u10.g());
        dVar.e(f5374c, u10.h());
        dVar.e(f5375d, null);
        dVar.e(f5376e, u10.j());
        dVar.e(f5377f, u10.k());
        dVar.e(f5378g, null);
        dVar.e(f5379h, null);
        dVar.e(f5380i, u10.a());
        dVar.e(f5381j, u10.i());
        dVar.e(f5382k, u10.b());
        dVar.e(f5383l, u10.d());
        dVar.e(f5384m, u10.c());
        dVar.e(f5385n, u10.e());
        dVar.e(f5386o, u10.f());
    }
}
