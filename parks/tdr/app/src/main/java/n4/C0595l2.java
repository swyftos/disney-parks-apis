package N4;

import java.io.IOException;

/* JADX INFO: renamed from: N4.l2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0595l2 implements W5.c {
    static final C0595l2 a = new C0595l2();
    private static final W5.b b;
    private static final W5.b c;
    private static final W5.b d;
    private static final W5.b e;
    private static final W5.b f;

    static {
        W5.b.C0040b c0040bA = W5.b.a("detectorMode");
        C0550f c0550f = new C0550f();
        c0550f.a(1);
        b = c0040bA.b(c0550f.b()).a();
        W5.b.C0040b c0040bA2 = W5.b.a("personDetectionMode");
        C0550f c0550f2 = new C0550f();
        c0550f2.a(2);
        c = c0040bA2.b(c0550f2.b()).a();
        W5.b.C0040b c0040bA3 = W5.b.a("landmarkDetectionMode");
        C0550f c0550f3 = new C0550f();
        c0550f3.a(3);
        d = c0040bA3.b(c0550f3.b()).a();
        W5.b.C0040b c0040bA4 = W5.b.a("preferredHardwareConfigs");
        C0550f c0550f4 = new C0550f();
        c0550f4.a(4);
        e = c0040bA4.b(c0550f4.b()).a();
        W5.b.C0040b c0040bA5 = W5.b.a("runConfig");
        C0550f c0550f5 = new C0550f();
        c0550f5.a(5);
        f = c0040bA5.b(c0550f5.b()).a();
    }

    private C0595l2() {
    }

    @Override // W5.c
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
