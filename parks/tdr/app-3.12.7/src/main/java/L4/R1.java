package L4;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class R1 implements T5.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final R1 f5716a = new R1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final T5.b f5717b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final T5.b f5718c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final T5.b f5719d;

    static {
        T5.b.C0126b c0126bA = T5.b.a("logEventKey");
        G0 g10 = new G0();
        g10.a(1);
        f5717b = c0126bA.b(g10.b()).a();
        T5.b.C0126b c0126bA2 = T5.b.a("eventCount");
        G0 g11 = new G0();
        g11.a(2);
        f5718c = c0126bA2.b(g11.b()).a();
        T5.b.C0126b c0126bA3 = T5.b.a("inferenceDurationStats");
        G0 g12 = new G0();
        g12.a(3);
        f5719d = c0126bA3.b(g12.b()).a();
    }

    private R1() {
    }

    @Override // T5.c
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        C1138b1 c1138b1 = (C1138b1) obj;
        T5.d dVar = (T5.d) obj2;
        dVar.e(f5717b, c1138b1.a());
        dVar.e(f5718c, c1138b1.c());
        dVar.e(f5719d, c1138b1.b());
    }
}
