package M4;

import com.google.android.gms.common.internal.C0819m;
import java.io.UnsupportedEncodingException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class K9 implements InterfaceC0481w9 {
    private final U6 a;
    private S8 b = new S8();
    private final int c;

    private K9(U6 u9, int i) {
        this.a = u9;
        U9.a();
        this.c = i;
    }

    public static InterfaceC0481w9 a(U6 u9) {
        return new K9(u9, 0);
    }

    public static InterfaceC0481w9 b(U6 u9, int i) {
        return new K9(u9, 1);
    }

    @Override // M4.InterfaceC0481w9
    public final String d() {
        U8 u8G = this.a.j().g();
        return (u8G == null || C0395p.b(u8G.k())) ? "NA" : (String) C0819m.l(u8G.k());
    }

    @Override // M4.InterfaceC0481w9
    public final InterfaceC0481w9 e(S8 s9) {
        this.b = s9;
        return this;
    }

    @Override // M4.InterfaceC0481w9
    public final byte[] f(int i, boolean z) {
        this.b.f(Boolean.valueOf(1 == (i ^ 1)));
        this.b.e(Boolean.FALSE);
        this.a.i(this.b.m());
        try {
            U9.a();
            if (i == 0) {
                return new Y5.d().j(L5.a).k(true).i().b(this.a.j()).getBytes("utf-8");
            }
            W6 w6J = this.a.j();
            O0 o0 = new O0();
            L5.a.a(o0);
            return o0.b().a(w6J);
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }

    @Override // M4.InterfaceC0481w9
    public final InterfaceC0481w9 g(T6 t9) {
        this.a.f(t9);
        return this;
    }

    @Override // M4.InterfaceC0481w9
    public final int zza() {
        return this.c;
    }
}
