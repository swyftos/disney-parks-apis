package L4;

import java.io.IOException;

/* JADX INFO: renamed from: L4.k3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C1242k3 implements T5.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final C1242k3 f6361a = new C1242k3();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final T5.b f6362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final T5.b f6363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final T5.b f6364d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final T5.b f6365e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final T5.b f6366f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final T5.b f6367g;

    static {
        T5.b.C0126b c0126bA = T5.b.a("maxMs");
        G0 g10 = new G0();
        g10.a(1);
        f6362b = c0126bA.b(g10.b()).a();
        T5.b.C0126b c0126bA2 = T5.b.a("minMs");
        G0 g11 = new G0();
        g11.a(2);
        f6363c = c0126bA2.b(g11.b()).a();
        T5.b.C0126b c0126bA3 = T5.b.a("avgMs");
        G0 g12 = new G0();
        g12.a(3);
        f6364d = c0126bA3.b(g12.b()).a();
        T5.b.C0126b c0126bA4 = T5.b.a("firstQuartileMs");
        G0 g13 = new G0();
        g13.a(4);
        f6365e = c0126bA4.b(g13.b()).a();
        T5.b.C0126b c0126bA5 = T5.b.a("medianMs");
        G0 g14 = new G0();
        g14.a(5);
        f6366f = c0126bA5.b(g14.b()).a();
        T5.b.C0126b c0126bA6 = T5.b.a("thirdQuartileMs");
        G0 g15 = new G0();
        g15.a(6);
        f6367g = c0126bA6.b(g15.b()).a();
    }

    private C1242k3() {
    }

    @Override // T5.c
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        C1343t6 c1343t6 = (C1343t6) obj;
        T5.d dVar = (T5.d) obj2;
        dVar.e(f6362b, c1343t6.c());
        dVar.e(f6363c, c1343t6.e());
        dVar.e(f6364d, c1343t6.a());
        dVar.e(f6365e, c1343t6.b());
        dVar.e(f6366f, c1343t6.d());
        dVar.e(f6367g, c1343t6.f());
    }
}
