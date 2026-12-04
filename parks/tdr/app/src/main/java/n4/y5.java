package N4;

import com.google.android.gms.common.internal.C0819m;
import java.io.UnsupportedEncodingException;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class y5 implements InterfaceC0626p5 {
    private final G3 a;
    private K4 b = new K4();

    private y5(G3 g3, int i) {
        this.a = g3;
        K5.a();
    }

    public static InterfaceC0626p5 a(G3 g3) {
        return new y5(g3, 0);
    }

    @Override // N4.InterfaceC0626p5
    public final String c() {
        N4 n4C = this.a.f().c();
        return (n4C == null || C0567h2.b(n4C.k())) ? "NA" : (String) C0819m.l(n4C.k());
    }

    @Override // N4.InterfaceC0626p5
    public final InterfaceC0626p5 d(F3 f3) {
        this.a.c(f3);
        return this;
    }

    @Override // N4.InterfaceC0626p5
    public final InterfaceC0626p5 e(K4 k4) {
        this.b = k4;
        return this;
    }

    @Override // N4.InterfaceC0626p5
    public final byte[] f(int i, boolean z) {
        this.b.f(Boolean.valueOf(1 == (i ^ 1)));
        this.b.e(Boolean.FALSE);
        this.a.e(this.b.m());
        try {
            K5.a();
            if (i == 0) {
                return new Y5.d().j(N2.a).k(true).i().b(this.a.f()).getBytes("utf-8");
            }
            I3 i3F = this.a.f();
            C0606n c0606n = new C0606n();
            N2.a.a(c0606n);
            return c0606n.b().a(i3F);
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }
}
