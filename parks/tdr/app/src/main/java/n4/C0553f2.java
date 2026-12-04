package N4;

import java.io.IOException;

/* JADX INFO: renamed from: N4.f2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0553f2 implements W5.c {
    static final C0553f2 a = new C0553f2();
    private static final W5.b b;
    private static final W5.b c;

    static {
        W5.b.C0040b c0040bA = W5.b.a("detectorOptions");
        C0550f c0550f = new C0550f();
        c0550f.a(1);
        b = c0040bA.b(c0550f.b()).a();
        W5.b.C0040b c0040bA2 = W5.b.a("errorCode");
        C0550f c0550f2 = new C0550f();
        c0550f2.a(2);
        c = c0040bA2.b(c0550f2.b()).a();
    }

    private C0553f2() {
    }

    @Override // W5.c
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
