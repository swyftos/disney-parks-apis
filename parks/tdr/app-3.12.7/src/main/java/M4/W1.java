package M4;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class W1 implements T5.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final W1 f8137a = new W1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final T5.b f8138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final T5.b f8139c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final T5.b f8140d;

    static {
        T5.b.C0126b c0126bA = T5.b.a("maxLabels");
        C1509f c1509f = new C1509f();
        c1509f.a(1);
        f8138b = c0126bA.b(c1509f.b()).a();
        T5.b.C0126b c0126bA2 = T5.b.a("confidenceThreshold");
        C1509f c1509f2 = new C1509f();
        c1509f2.a(2);
        f8139c = c0126bA2.b(c1509f2.b()).a();
        T5.b.C0126b c0126bA3 = T5.b.a("customLocalModelOptions");
        C1509f c1509f3 = new C1509f();
        c1509f3.a(3);
        f8140d = c0126bA3.b(c1509f3.b()).a();
    }

    private W1() {
    }

    @Override // T5.c
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
