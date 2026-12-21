package L4;

import java.io.IOException;

/* JADX INFO: renamed from: L4.t5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C1342t5 implements T5.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final C1342t5 f6494a = new C1342t5();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final T5.b f6495b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final T5.b f6496c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final T5.b f6497d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final T5.b f6498e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final T5.b f6499f;

    static {
        T5.b.C0126b c0126bA = T5.b.a("xMin");
        G0 g10 = new G0();
        g10.a(1);
        f6495b = c0126bA.b(g10.b()).a();
        T5.b.C0126b c0126bA2 = T5.b.a("yMin");
        G0 g11 = new G0();
        g11.a(2);
        f6496c = c0126bA2.b(g11.b()).a();
        T5.b.C0126b c0126bA3 = T5.b.a("xMax");
        G0 g12 = new G0();
        g12.a(3);
        f6497d = c0126bA3.b(g12.b()).a();
        T5.b.C0126b c0126bA4 = T5.b.a("yMax");
        G0 g13 = new G0();
        g13.a(4);
        f6498e = c0126bA4.b(g13.b()).a();
        T5.b.C0126b c0126bA5 = T5.b.a("confidenceScore");
        G0 g14 = new G0();
        g14.a(5);
        f6499f = c0126bA5.b(g14.b()).a();
    }

    private C1342t5() {
    }

    @Override // T5.c
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        I8 i10 = (I8) obj;
        T5.d dVar = (T5.d) obj2;
        dVar.e(f6495b, i10.c());
        dVar.e(f6496c, i10.e());
        dVar.e(f6497d, i10.b());
        dVar.e(f6498e, i10.d());
        dVar.e(f6499f, i10.a());
    }
}
