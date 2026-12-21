package L4;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class R3 implements T5.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final R3 f5721a = new R3();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final T5.b f5722b;

    static {
        T5.b.C0126b c0126bA = T5.b.a("errorCode");
        G0 g10 = new G0();
        g10.a(1);
        f5722b = c0126bA.b(g10.b()).a();
    }

    private R3() {
    }

    @Override // T5.c
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        ((T5.d) obj2).e(f5722b, ((C1257l7) obj).a());
    }
}
