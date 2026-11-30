package fr0;

/* JADX INFO: loaded from: classes10.dex */
public class o extends lr0.c {
    private byte[] m;
    byte[] n;
    byte[] o;
    byte[] p;
    private yq0.b k = new yq0.b();
    private String l = "UTF-8";
    private er0.c q = er0.c.c;

    private void x() throws or0.g {
        p pVarC = C();
        g gVarY = y();
        i iVarC = gVarY.c();
        if (m()) {
            pVarC.g(k(), gVarY);
        }
        a();
        K(w(i(), gVarY.a(new k(this.o, this.p, j()), z(), pVarC.e(k(), A(), iVarC, i(), l()).getEncoded(), i(), l())));
    }

    public byte[] A() {
        return this.n;
    }

    public String B() {
        return h("enc");
    }

    public p C() throws or0.e {
        return D(true);
    }

    p D(boolean z) throws or0.e {
        String strE = e();
        if (strE == null) {
            throw new or0.e("Encryption key management algorithm header (alg) not set.");
        }
        if (z) {
            d().a(strE);
        }
        return (p) er0.e.b().d().a(strE);
    }

    public String E() throws or0.g {
        return G();
    }

    public byte[] F() throws or0.g {
        if (this.m == null) {
            x();
        }
        return this.m;
    }

    public String G() throws or0.g {
        return or0.i.e(F(), this.l);
    }

    public void H(er0.c cVar) {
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

    @Override // lr0.c
    protected void q(String[] strArr) throws or0.g {
        if (strArr.length != 5) {
            throw new or0.g("A JWE Compact Serialization must have exactly 5 parts separated by period ('.') characters");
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

    byte[] w(lr0.b bVar, byte[] bArr) throws or0.g {
        String strF = bVar.f("zip");
        return strF != null ? ((qr0.a) er0.e.b().a().a(strF)).decompress(bArr) : bArr;
    }

    public g y() throws or0.e {
        String strB = B();
        if (strB == null) {
            throw new or0.e("Content encryption header (enc) not set.");
        }
        this.q.a(strB);
        return (g) er0.e.b().c().a(strB);
    }

    byte[] z() {
        return or0.i.a(g());
    }
}
