package N4;

import java.io.IOException;

/* JADX INFO: renamed from: N4.s2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0643s2 implements W5.c {
    static final C0643s2 a = new C0643s2();
    private static final W5.b b;
    private static final W5.b c;
    private static final W5.b d;

    static {
        W5.b.C0040b c0040bA = W5.b.a("languageOption");
        C0550f c0550f = new C0550f();
        c0550f.a(3);
        b = c0040bA.b(c0550f.b()).a();
        W5.b.C0040b c0040bA2 = W5.b.a("isUsingLegacyApi");
        C0550f c0550f2 = new C0550f();
        c0550f2.a(4);
        c = c0040bA2.b(c0550f2.b()).a();
        W5.b.C0040b c0040bA3 = W5.b.a("sdkVersion");
        C0550f c0550f3 = new C0550f();
        c0550f3.a(5);
        d = c0040bA3.b(c0550f3.b()).a();
    }

    private C0643s2() {
    }

    @Override // W5.c
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
