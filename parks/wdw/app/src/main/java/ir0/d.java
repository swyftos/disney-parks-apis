package ir0;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.Key;
import or0.i;

/* JADX INFO: loaded from: classes10.dex */
public class d extends lr0.c {
    private byte[] k;
    private String l = "UTF-8";
    private String m;
    private Boolean n;

    public d() {
        if (Boolean.getBoolean("org.jose4j.jws.default-allow-none")) {
            return;
        }
        p(er0.c.d);
    }

    private byte[] A() throws or0.g {
        if (!D()) {
            return i.a(lr0.a.b(g(), y()));
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write(i.a(g()));
            byteArrayOutputStream.write(46);
            byteArrayOutputStream.write(this.k);
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            throw new or0.g("This should never happen from a ByteArrayOutputStream", e);
        }
    }

    private String B() {
        return i.e(this.k, this.l);
    }

    private e x(boolean z) throws or0.e {
        String strE = e();
        if (strE == null) {
            throw new or0.e("Signature algorithm header (alg) not set.");
        }
        if (z) {
            d().a(strE);
        }
        return (e) er0.e.b().e().a(strE);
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

    public boolean G() throws or0.g {
        e eVarW = w();
        Key keyK = k();
        if (m()) {
            eVarW.b(keyK);
        }
        if (this.n == null) {
            a();
            this.n = Boolean.valueOf(eVarW.h(z(), keyK, A(), l()));
        }
        return this.n.booleanValue();
    }

    @Override // lr0.c
    protected boolean n(String str) {
        return "b64".equals(str);
    }

    @Override // lr0.c
    protected void o() {
        this.n = null;
    }

    @Override // lr0.c
    protected void q(String[] strArr) throws or0.g {
        if (strArr.length != 3) {
            throw new or0.g("A JWS Compact Serialization must have exactly 3 parts separated by period ('.') characters");
        }
        s(strArr[0]);
        E(strArr[1]);
        F(this.a.a(strArr[2]));
    }

    public e w() throws or0.e {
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
