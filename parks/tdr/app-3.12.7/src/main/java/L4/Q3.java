package L4;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class Q3 implements T5.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Q3 f5707a = new Q3();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final T5.b f5708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final T5.b f5709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final T5.b f5710d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final T5.b f5711e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final T5.b f5712f;

    static {
        T5.b.C0126b c0126bA = T5.b.a("inferenceCommonLogEvent");
        G0 g10 = new G0();
        g10.a(1);
        f5708b = c0126bA.b(g10.b()).a();
        T5.b.C0126b c0126bA2 = T5.b.a("options");
        G0 g11 = new G0();
        g11.a(2);
        f5709c = c0126bA2.b(g11.b()).a();
        T5.b.C0126b c0126bA3 = T5.b.a("detectedBarcodeFormats");
        G0 g12 = new G0();
        g12.a(3);
        f5710d = c0126bA3.b(g12.b()).a();
        T5.b.C0126b c0126bA4 = T5.b.a("detectedBarcodeValueTypes");
        G0 g13 = new G0();
        g13.a(4);
        f5711e = c0126bA4.b(g13.b()).a();
        T5.b.C0126b c0126bA5 = T5.b.a("imageInfo");
        G0 g14 = new G0();
        g14.a(5);
        f5712f = c0126bA5.b(g14.b()).a();
    }

    private Q3() {
    }

    @Override // T5.c
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        C1224i7 c1224i7 = (C1224i7) obj;
        T5.d dVar = (T5.d) obj2;
        dVar.e(f5708b, c1224i7.d());
        dVar.e(f5709c, c1224i7.e());
        dVar.e(f5710d, c1224i7.a());
        dVar.e(f5711e, c1224i7.b());
        dVar.e(f5712f, c1224i7.c());
    }
}
