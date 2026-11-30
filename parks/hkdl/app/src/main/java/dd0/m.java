package dd0;

import java.io.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class m implements Serializable {
    private static final long serialVersionUID = 1;
    private boolean a;
    private boolean c;
    private boolean e;
    private boolean g;
    private boolean i;
    private boolean k;
    private boolean m;
    private boolean o;
    private int b = 0;
    private long d = 0;
    private String f = "";
    private boolean h = false;
    private int j = 1;
    private String l = "";
    private String p = "";
    private a n = a.UNSPECIFIED;

    public enum a {
        FROM_NUMBER_WITH_PLUS_SIGN,
        FROM_NUMBER_WITH_IDD,
        FROM_NUMBER_WITHOUT_PLUS_SIGN,
        FROM_DEFAULT_COUNTRY,
        UNSPECIFIED
    }

    public m a() {
        this.m = false;
        this.n = a.UNSPECIFIED;
        return this;
    }

    public boolean b(m mVar) {
        if (mVar == null) {
            return false;
        }
        if (this == mVar) {
            return true;
        }
        return this.b == mVar.b && this.d == mVar.d && this.f.equals(mVar.f) && this.h == mVar.h && this.j == mVar.j && this.l.equals(mVar.l) && this.n == mVar.n && this.p.equals(mVar.p) && n() == mVar.n();
    }

    public int c() {
        return this.b;
    }

    public a d() {
        return this.n;
    }

    public String e() {
        return this.f;
    }

    public boolean equals(Object obj) {
        return (obj instanceof m) && b((m) obj);
    }

    public long f() {
        return this.d;
    }

    public int g() {
        return this.j;
    }

    public String h() {
        return this.p;
    }

    public int hashCode() {
        return ((((((((((((((((2173 + c()) * 53) + Long.valueOf(f()).hashCode()) * 53) + e().hashCode()) * 53) + (o() ? 1231 : 1237)) * 53) + g()) * 53) + i().hashCode()) * 53) + d().hashCode()) * 53) + h().hashCode()) * 53) + (n() ? 1231 : 1237);
    }

    public String i() {
        return this.l;
    }

    public boolean j() {
        return this.m;
    }

    public boolean k() {
        return this.e;
    }

    public boolean l() {
        return this.g;
    }

    public boolean m() {
        return this.i;
    }

    public boolean n() {
        return this.o;
    }

    public boolean o() {
        return this.h;
    }

    public m p(int i) {
        this.a = true;
        this.b = i;
        return this;
    }

    public m q(a aVar) {
        aVar.getClass();
        this.m = true;
        this.n = aVar;
        return this;
    }

    public m r(String str) {
        str.getClass();
        this.e = true;
        this.f = str;
        return this;
    }

    public m s(boolean z) {
        this.g = true;
        this.h = z;
        return this;
    }

    public m t(long j) {
        this.c = true;
        this.d = j;
        return this;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Country Code: ");
        sb.append(this.b);
        sb.append(" National Number: ");
        sb.append(this.d);
        if (l() && o()) {
            sb.append(" Leading Zero(s): true");
        }
        if (m()) {
            sb.append(" Number of leading zeros: ");
            sb.append(this.j);
        }
        if (k()) {
            sb.append(" Extension: ");
            sb.append(this.f);
        }
        if (j()) {
            sb.append(" Country Code Source: ");
            sb.append(this.n);
        }
        if (n()) {
            sb.append(" Preferred Domestic Carrier Code: ");
            sb.append(this.p);
        }
        return sb.toString();
    }

    public m u(int i) {
        this.i = true;
        this.j = i;
        return this;
    }

    public m v(String str) {
        str.getClass();
        this.o = true;
        this.p = str;
        return this;
    }

    public m w(String str) {
        str.getClass();
        this.k = true;
        this.l = str;
        return this;
    }
}
