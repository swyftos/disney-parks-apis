package pp0;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class o extends vp0.c {
    private byte[] m;
    byte[] n;
    byte[] o;
    byte[] p;
    private ip0.b k = new ip0.b();
    private String l = "UTF-8";
    private op0.c q = op0.c.c;

    private void x() throws yp0.g {
        p pVarC = C();
        g gVarY = y();
        i iVarC = gVarY.c();
        if (m()) {
            pVarC.a(k(), gVarY);
        }
        a();
        K(w(i(), gVarY.f(new k(this.o, this.p, j()), z(), pVarC.g(k(), A(), iVarC, i(), l()).getEncoded(), i(), l())));
    }

    public byte[] A() {
        return this.n;
    }

    public String B() {
        return h("enc");
    }

    public p C() throws yp0.e {
        return D(true);
    }

    p D(boolean z) throws yp0.e {
        String strE = e();
        if (strE == null) {
            throw new yp0.e("Encryption key management algorithm header (alg) not set.");
        }
        if (z) {
            d().a(strE);
        }
        return (p) op0.e.b().d().a(strE);
    }

    public String E() throws yp0.g {
        return G();
    }

    public byte[] F() throws yp0.g {
        if (this.m == null) {
            x();
        }
        return this.m;
    }

    public String G() throws yp0.g {
        return yp0.i.e(F(), this.l);
    }

    public void H(op0.c cVar) {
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

    @Override // vp0.c
    protected void q(String[] strArr) throws yp0.g {
        if (strArr.length != 5) {
            throw new yp0.g("A JWE Compact Serialization must have exactly 5 parts separated by period ('.') characters");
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

    byte[] w(vp0.b bVar, byte[] bArr) throws yp0.g {
        String strF = bVar.f("zip");
        return strF != null ? ((aq0.a) op0.e.b().a().a(strF)).decompress(bArr) : bArr;
    }

    public g y() throws yp0.e {
        String strB = B();
        if (strB == null) {
            throw new yp0.e("Content encryption header (enc) not set.");
        }
        this.q.a(strB);
        return (g) op0.e.b().c().a(strB);
    }

    byte[] z() {
        return yp0.i.a(g());
    }
}
