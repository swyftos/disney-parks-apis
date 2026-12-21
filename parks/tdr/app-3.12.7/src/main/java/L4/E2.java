package L4;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class E2 implements T5.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final E2 f5412a = new E2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final T5.b f5413b;

    static {
        T5.b.C0126b c0126bA = T5.b.a("format");
        G0 g10 = new G0();
        g10.a(1);
        f5413b = c0126bA.b(g10.b()).a();
    }

    private E2() {
    }

    @Override // T5.c
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        ((T5.d) obj2).e(f5413b, ((C1314q9) obj).a());
    }
}
