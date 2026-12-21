package L4;

import java.io.IOException;

/* JADX INFO: renamed from: L4.s5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C1331s5 implements T5.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final C1331s5 f6480a = new C1331s5();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final T5.b f6481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final T5.b f6482c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final T5.b f6483d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final T5.b f6484e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final T5.b f6485f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final T5.b f6486g;

    static {
        T5.b.C0126b c0126bA = T5.b.a("appName");
        G0 g10 = new G0();
        g10.a(1);
        f6481b = c0126bA.b(g10.b()).a();
        T5.b.C0126b c0126bA2 = T5.b.a("sessionId");
        G0 g11 = new G0();
        g11.a(2);
        f6482c = c0126bA2.b(g11.b()).a();
        T5.b.C0126b c0126bA3 = T5.b.a("startZoomLevel");
        G0 g12 = new G0();
        g12.a(3);
        f6483d = c0126bA3.b(g12.b()).a();
        T5.b.C0126b c0126bA4 = T5.b.a("endZoomLevel");
        G0 g13 = new G0();
        g13.a(4);
        f6484e = c0126bA4.b(g13.b()).a();
        T5.b.C0126b c0126bA5 = T5.b.a("durationMs");
        G0 g14 = new G0();
        g14.a(5);
        f6485f = c0126bA5.b(g14.b()).a();
        T5.b.C0126b c0126bA6 = T5.b.a("predictedArea");
        G0 g15 = new G0();
        g15.a(6);
        f6486g = c0126bA6.b(g15.b()).a();
    }

    private C1331s5() {
    }

    @Override // T5.c
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        J8 j10 = (J8) obj;
        T5.d dVar = (T5.d) obj2;
        dVar.e(f6481b, j10.e());
        dVar.e(f6482c, j10.f());
        dVar.e(f6483d, j10.c());
        dVar.e(f6484e, j10.b());
        dVar.e(f6485f, j10.d());
        dVar.e(f6486g, j10.a());
    }
}
