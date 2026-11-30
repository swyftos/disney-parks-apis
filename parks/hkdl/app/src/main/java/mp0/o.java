package mp0;

import com.wdpr.ee.ra.rahybrid.util.Constants;
import io.jsonwebtoken.Header;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class o extends sp0.c {
    private byte[] m;
    byte[] n;
    byte[] o;
    byte[] p;
    private fp0.b k = new fp0.b();
    private String l = Constants.UTF_8;
    private lp0.c q = lp0.c.c;

    private void x() throws vp0.g {
        p pVarC = C();
        g gVarY = y();
        i iVarB = gVarY.b();
        if (m()) {
            pVarC.g(k(), gVarY);
        }
        a();
        K(w(i(), gVarY.e(new k(this.o, this.p, j()), z(), pVarC.c(k(), A(), iVarB, i(), l()).getEncoded(), i(), l())));
    }

    public byte[] A() {
        return this.n;
    }

    public String B() {
        return h("enc");
    }

    public p C() throws vp0.e {
        return D(true);
    }

    p D(boolean z) throws vp0.e {
        String strE = e();
        if (strE == null) {
            throw new vp0.e("Encryption key management algorithm header (alg) not set.");
        }
        if (z) {
            d().a(strE);
        }
        return (p) lp0.e.b().d().a(strE);
    }

    public String E() throws vp0.g {
        return G();
    }

    public byte[] F() throws vp0.g {
        if (this.m == null) {
            x();
        }
        return this.m;
    }

    public String G() throws vp0.g {
        return vp0.i.e(F(), this.l);
    }

    public void H(lp0.c cVar) {
        this.q = cVar;
    }

    public void I(String str) {
        J(this.k.a(str));
    }

    public void J(byte[] bArr) {
        this.o = bArr;
    }

    public void K(byte[] bArr) {
        this.m = bArr;
    }

    @Override // sp0.c
    protected void q(String[] strArr) throws vp0.g {
        if (strArr.length != 5) {
            throw new vp0.g("A JWE Compact Serialization must have exactly 5 parts separated by period ('.') characters");
        }
        s(strArr[0]);
        this.n = this.k.a(strArr[1]);
        I(strArr[2]);
        String str = strArr[3];
        b(str, "Encoded JWE Ciphertext");
        this.p = this.k.a(str);
        String str2 = strArr[4];
        b(str2, "Encoded JWE Authentication Tag");
        t(this.k.a(str2));
    }

    byte[] w(sp0.b bVar, byte[] bArr) throws vp0.g {
        String strF = bVar.f(Header.COMPRESSION_ALGORITHM);
        return strF != null ? ((xp0.a) lp0.e.b().a().a(strF)).decompress(bArr) : bArr;
    }

    public g y() throws vp0.e {
        String strB = B();
        if (strB == null) {
            throw new vp0.e("Content encryption header (enc) not set.");
        }
        this.q.a(strB);
        return (g) lp0.e.b().c().a(strB);
    }

    byte[] z() {
        return vp0.i.a(g());
    }
}
