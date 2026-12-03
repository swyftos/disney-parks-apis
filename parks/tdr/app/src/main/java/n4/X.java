package N4;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class X implements W5.c {
    static final X a = new X();
    private static final W5.b b;
    private static final W5.b c;
    private static final W5.b d;

    static {
        W5.b.C0040b c0040bA = W5.b.a("logEventKey");
        C0550f c0550f = new C0550f();
        c0550f.a(1);
        b = c0040bA.b(c0550f.b()).a();
        W5.b.C0040b c0040bA2 = W5.b.a("eventCount");
        C0550f c0550f2 = new C0550f();
        c0550f2.a(2);
        c = c0040bA2.b(c0550f2.b()).a();
        W5.b.C0040b c0040bA3 = W5.b.a("inferenceDurationStats");
        C0550f c0550f3 = new C0550f();
        c0550f3.a(3);
        d = c0040bA3.b(c0550f3.b()).a();
    }

    private X() {
    }

    @Override // W5.c
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
