package sp0;

import io.jsonwebtoken.Header;
import io.jsonwebtoken.JwsHeader;
import java.security.Key;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import mp0.o;
import vp0.g;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public abstract class c {
    private static final hp0.a j = new hp0.a();
    private byte[] c;
    private Key d;
    protected String f;
    protected fp0.b a = new fp0.b();
    protected b b = new b();
    protected boolean e = true;
    private lp0.c g = lp0.c.c;
    private Set<String> h = Collections.EMPTY_SET;
    private hp0.a i = j;

    public static c c(String str) throws g {
        c dVar;
        String[] strArrA = a.a(str);
        if (strArrA.length == 5) {
            dVar = new o();
        } else {
            if (strArrA.length != 3) {
                throw new g("Invalid JOSE Compact Serialization. Expecting either 3 or 5 parts for JWS or JWE respectively but was " + strArrA.length + ".");
            }
            dVar = new pp0.d();
        }
        dVar.q(strArrA);
        dVar.f = str;
        return dVar;
    }

    protected void a() throws g {
        Object objD = this.b.d(JwsHeader.CRITICAL);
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

    protected lp0.c d() {
        return this.g;
    }

    public String e() {
        return h(JwsHeader.ALGORITHM);
    }

    public String f() {
        return h(Header.CONTENT_TYPE);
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

    protected hp0.a l() {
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

    public void p(lp0.c cVar) {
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

    public void v(hp0.a aVar) {
        this.i = aVar;
    }
}
