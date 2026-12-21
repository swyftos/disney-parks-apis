package L4;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class S1 implements T5.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final S1 f5731a = new S1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final T5.b f5732b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final T5.b f5733c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final T5.b f5734d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final T5.b f5735e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final T5.b f5736f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final T5.b f5737g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final T5.b f5738h;

    static {
        T5.b.C0126b c0126bA = T5.b.a("errorCode");
        G0 g10 = new G0();
        g10.a(1);
        f5732b = c0126bA.b(g10.b()).a();
        T5.b.C0126b c0126bA2 = T5.b.a("hasResult");
        G0 g11 = new G0();
        g11.a(2);
        f5733c = c0126bA2.b(g11.b()).a();
        T5.b.C0126b c0126bA3 = T5.b.a("isColdCall");
        G0 g12 = new G0();
        g12.a(3);
        f5734d = c0126bA3.b(g12.b()).a();
        T5.b.C0126b c0126bA4 = T5.b.a("imageInfo");
        G0 g13 = new G0();
        g13.a(4);
        f5735e = c0126bA4.b(g13.b()).a();
        T5.b.C0126b c0126bA5 = T5.b.a("options");
        G0 g14 = new G0();
        g14.a(5);
        f5736f = c0126bA5.b(g14.b()).a();
        T5.b.C0126b c0126bA6 = T5.b.a("detectedBarcodeFormats");
        G0 g15 = new G0();
        g15.a(6);
        f5737g = c0126bA6.b(g15.b()).a();
        T5.b.C0126b c0126bA7 = T5.b.a("detectedBarcodeValueTypes");
        G0 g16 = new G0();
        g16.a(7);
        f5738h = c0126bA7.b(g16.b()).a();
    }

    private S1() {
    }

    @Override // T5.c
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        Z0 z10 = (Z0) obj;
        T5.d dVar = (T5.d) obj2;
        dVar.e(f5732b, z10.c());
        dVar.e(f5733c, null);
        dVar.e(f5734d, z10.e());
        dVar.e(f5735e, null);
        dVar.e(f5736f, z10.d());
        dVar.e(f5737g, z10.a());
        dVar.e(f5738h, z10.b());
    }
}
