package sp0;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.Key;
import yp0.i;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class d extends vp0.c {
    private byte[] k;
    private String l = "UTF-8";
    private String m;
    private Boolean n;

    public d() {
        if (Boolean.getBoolean("org.jose4j.jws.default-allow-none")) {
            return;
        }
        p(op0.c.d);
    }

    private byte[] A() throws yp0.g {
        if (!D()) {
            return i.a(vp0.a.b(g(), y()));
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write(i.a(g()));
            byteArrayOutputStream.write(46);
            byteArrayOutputStream.write(this.k);
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            throw new yp0.g("This should never happen from a ByteArrayOutputStream", e);
        }
    }

    private String B() {
        return i.e(this.k, this.l);
    }

    private e x(boolean z) throws yp0.e {
        String strE = e();
        if (strE == null) {
            throw new yp0.e("Signature algorithm header (alg) not set.");
        }
        if (z) {
            d().a(strE);
        }
        return (e) op0.e.b().e().a(strE);
    }

    public String C() {
        return B();
    }

    protected boolean D() {
        Object objD = this.b.d("b64");
        return (objD == null || !(objD instanceof Boolean) || ((Boolean) objD).booleanValue()) ? false : true;
    }

    public void E(String str) {
        this.m = str;
        this.k = this.a.a(str);
    }

    protected void F(byte[] bArr) {
        t(bArr);
    }

    public boolean G() throws yp0.g {
        e eVarW = w();
        Key keyK = k();
        if (m()) {
            eVarW.b(keyK);
        }
        if (this.n == null) {
            a();
            this.n = Boolean.valueOf(eVarW.d(z(), keyK, A(), l()));
        }
        return this.n.booleanValue();
    }

    @Override // vp0.c
    protected boolean n(String str) {
        return "b64".equals(str);
    }

    @Override // vp0.c
    protected void o() {
        this.n = null;
    }

    @Override // vp0.c
    protected void q(String[] strArr) throws yp0.g {
        if (strArr.length != 3) {
            throw new yp0.g("A JWS Compact Serialization must have exactly 3 parts separated by period ('.') characters");
        }
        s(strArr[0]);
        E(strArr[1]);
        F(this.a.a(strArr[2]));
    }

    public e w() throws yp0.e {
        return x(true);
    }

    public String y() {
        String str = this.m;
        return str != null ? str : this.a.e(this.k);
    }

    protected byte[] z() {
        return j();
    }
}
