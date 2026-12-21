package L4;

import java.io.IOException;

/* JADX INFO: renamed from: L4.u3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C1351u3 implements T5.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final C1351u3 f6533a = new C1351u3();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final T5.b f6534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final T5.b f6535c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final T5.b f6536d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final T5.b f6537e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final T5.b f6538f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final T5.b f6539g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final T5.b f6540h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final T5.b f6541i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final T5.b f6542j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final T5.b f6543k;

    static {
        T5.b.C0126b c0126bA = T5.b.a("durationMs");
        G0 g10 = new G0();
        g10.a(1);
        f6534b = c0126bA.b(g10.b()).a();
        T5.b.C0126b c0126bA2 = T5.b.a("errorCode");
        G0 g11 = new G0();
        g11.a(2);
        f6535c = c0126bA2.b(g11.b()).a();
        T5.b.C0126b c0126bA3 = T5.b.a("isColdCall");
        G0 g12 = new G0();
        g12.a(3);
        f6536d = c0126bA3.b(g12.b()).a();
        T5.b.C0126b c0126bA4 = T5.b.a("autoManageModelOnBackground");
        G0 g13 = new G0();
        g13.a(4);
        f6537e = c0126bA4.b(g13.b()).a();
        T5.b.C0126b c0126bA5 = T5.b.a("autoManageModelOnLowMemory");
        G0 g14 = new G0();
        g14.a(5);
        f6538f = c0126bA5.b(g14.b()).a();
        T5.b.C0126b c0126bA6 = T5.b.a("isNnApiEnabled");
        G0 g15 = new G0();
        g15.a(6);
        f6539g = c0126bA6.b(g15.b()).a();
        T5.b.C0126b c0126bA7 = T5.b.a("eventsCount");
        G0 g16 = new G0();
        g16.a(7);
        f6540h = c0126bA7.b(g16.b()).a();
        T5.b.C0126b c0126bA8 = T5.b.a("otherErrors");
        G0 g17 = new G0();
        g17.a(8);
        f6541i = c0126bA8.b(g17.b()).a();
        T5.b.C0126b c0126bA9 = T5.b.a("remoteConfigValueForAcceleration");
        G0 g18 = new G0();
        g18.a(9);
        f6542j = c0126bA9.b(g18.b()).a();
        T5.b.C0126b c0126bA10 = T5.b.a("isAccelerated");
        G0 g19 = new G0();
        g19.a(10);
        f6543k = c0126bA10.b(g19.b()).a();
    }

    private C1351u3() {
    }

    @Override // T5.c
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        G6 g10 = (G6) obj;
        T5.d dVar = (T5.d) obj2;
        dVar.e(f6534b, g10.e());
        dVar.e(f6535c, g10.a());
        dVar.e(f6536d, g10.d());
        dVar.e(f6537e, g10.b());
        dVar.e(f6538f, g10.c());
        dVar.e(f6539g, null);
        dVar.e(f6540h, null);
        dVar.e(f6541i, null);
        dVar.e(f6542j, null);
        dVar.e(f6543k, null);
    }
}
