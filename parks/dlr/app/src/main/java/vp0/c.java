package vp0;

import java.security.Key;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import pp0.o;
import yp0.g;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public abstract class c {
    private static final kp0.a j = new kp0.a();
    private byte[] c;
    private Key d;
    protected String f;
    protected ip0.b a = new ip0.b();
    protected b b = new b();
    protected boolean e = true;
    private op0.c g = op0.c.c;
    private Set<String> h = Collections.EMPTY_SET;
    private kp0.a i = j;

    public static c c(String str) throws g {
        c dVar;
        String[] strArrA = a.a(str);
        if (strArrA.length == 5) {
            dVar = new o();
        } else {
            if (strArrA.length != 3) {
                throw new g("Invalid JOSE Compact Serialization. Expecting either 3 or 5 parts for JWS or JWE respectively but was " + strArrA.length + ".");
            }
            dVar = new sp0.d();
        }
        dVar.q(strArrA);
        dVar.f = str;
        return dVar;
    }

    protected void a() throws g {
        Object objD = this.b.d("crit");
        if (objD != null) {
            try {
                for (String str : (List) objD) {
                    if (!this.h.contains(str) && !n(str)) {
                        throw new g("Unrecognized header '" + str + "' marked as critical.");
                    }
                }
            } catch (ClassCastException unused) {
                throw new g("crit header value not an array.");
            }
        }
    }

    protected void b(String str, String str2) throws g {
        if (str == null || str.length() == 0) {
            throw new g("The " + str2 + " cannot be empty.");
        }
    }

    protected op0.c d() {
        return this.g;
    }

    public String e() {
        return h("alg");
    }

    public String f() {
        return h("cty");
    }

    protected String g() {
        return this.b.a();
    }

    public String h(String str) {
        return this.b.f(str);
    }

    public b i() {
        return this.b;
    }

    protected byte[] j() {
        return this.c;
    }

    public Key k() {
        return this.d;
    }

    protected kp0.a l() {
        return this.i;
    }

    public boolean m() {
        return this.e;
    }

    protected boolean n(String str) {
        return false;
    }

    protected void o() {
    }

    public void p(op0.c cVar) {
        this.g = cVar;
    }

    protected abstract void q(String[] strArr) throws g;

    public void r(boolean z) {
        this.e = z;
    }

    protected void s(String str) throws g {
        b(str, "Encoded Header");
        this.b.g(str);
    }

    protected void t(byte[] bArr) {
        this.c = bArr;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(i().b());
        if (this.f != null) {
            sb.append("->");
            sb.append(this.f);
        }
        return sb.toString();
    }

    public void u(Key key) {
        Key key2 = this.d;
        if (key != null ? key2 == null || !key.equals(key2) : key2 != null) {
            o();
        }
        this.d = key;
    }

    public void v(kp0.a aVar) {
        this.i = aVar;
    }
}
