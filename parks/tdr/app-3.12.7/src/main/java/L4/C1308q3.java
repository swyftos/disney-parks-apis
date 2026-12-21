package L4;

import java.io.IOException;

/* JADX INFO: renamed from: L4.q3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C1308q3 implements T5.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final C1308q3 f6453a = new C1308q3();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final T5.b f6454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final T5.b f6455c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final T5.b f6456d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final T5.b f6457e;

    static {
        T5.b.C0126b c0126bA = T5.b.a("imageFormat");
        G0 g10 = new G0();
        g10.a(1);
        f6454b = c0126bA.b(g10.b()).a();
        T5.b.C0126b c0126bA2 = T5.b.a("originalImageSize");
        G0 g11 = new G0();
        g11.a(2);
        f6455c = c0126bA2.b(g11.b()).a();
        T5.b.C0126b c0126bA3 = T5.b.a("compressedImageSize");
        G0 g12 = new G0();
        g12.a(3);
        f6456d = c0126bA3.b(g12.b()).a();
        T5.b.C0126b c0126bA4 = T5.b.a("isOdmlImage");
        G0 g13 = new G0();
        g13.a(4);
        f6457e = c0126bA4.b(g13.b()).a();
    }

    private C1308q3() {
    }

    @Override // T5.c
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        A6 a10 = (A6) obj;
        T5.d dVar = (T5.d) obj2;
        dVar.e(f6454b, a10.a());
        dVar.e(f6455c, a10.b());
        dVar.e(f6456d, null);
        dVar.e(f6457e, null);
    }
}
