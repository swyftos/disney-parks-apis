package io.realm;

import io.realm.internal.OsList;
import io.realm.internal.OsResults;
import io.realm.internal.Table;
import io.realm.internal.TableQuery;
import io.realm.internal.Util;
import java.util.Date;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class RealmQuery<E> {
    private final Table a;
    private final AbstractC1477a b;
    private final TableQuery c;
    private final AbstractC1502e0 d;
    private Class<E> e;
    private String f;
    private final boolean g;
    private final io.realm.internal.k h;

    private RealmQuery(M m, Class<E> cls) {
        this.b = m;
        this.e = cls;
        boolean zD = D(cls);
        this.g = !zD;
        if (!zD) {
            throw new UnsupportedOperationException("Queries on primitive lists are not yet supported");
        }
        AbstractC1502e0 abstractC1502e0K = m.Y().k(cls);
        this.d = abstractC1502e0K;
        Table tableM = abstractC1502e0K.m();
        this.a = tableM;
        this.h = null;
        this.c = tableM.T();
    }

    private static boolean D(Class<?> cls) {
        return Z.class.isAssignableFrom(cls);
    }

    private boolean E() {
        return this.f != null;
    }

    private OsResults H() {
        this.b.i();
        return k(this.c, false).d;
    }

    static <E extends Z> RealmQuery<E> h(C1574n c1574n, String str) {
        return new RealmQuery<>(c1574n, str);
    }

    static <E extends Z> RealmQuery<E> i(M m, Class<E> cls) {
        return new RealmQuery<>(m, cls);
    }

    static <E> RealmQuery<E> j(W<E> w) {
        return w.a == null ? new RealmQuery<>(w.d, w.t(), w.b) : new RealmQuery<>(w.d, w.t(), w.a);
    }

    private C1508f0<E> k(TableQuery tableQuery, boolean z) {
        OsResults osResultsE = OsResults.e(this.b.e, tableQuery);
        C1508f0<E> c1508f0 = E() ? new C1508f0<>(this.b, osResultsE, this.f) : new C1508f0<>(this.b, osResultsE, this.e);
        if (z) {
            c1508f0.j();
        }
        return c1508f0;
    }

    private long y() {
        return this.c.m();
    }

    public RealmQuery<E> A(String str, Long[] lArr) {
        this.b.i();
        if (lArr == null || lArr.length == 0) {
            a();
            return this;
        }
        N[] nArr = new N[lArr.length];
        for (int i = 0; i < lArr.length; i++) {
            nArr[i] = N.h(lArr[i]);
        }
        this.c.p(this.b.Y().j(), str, nArr);
        return this;
    }

    public RealmQuery<E> B(String str, String[] strArr) {
        return C(str, strArr, EnumC1507f.SENSITIVE);
    }

    public RealmQuery<E> C(String str, String[] strArr, EnumC1507f enumC1507f) {
        this.b.i();
        if (strArr == null || strArr.length == 0) {
            a();
            return this;
        }
        N[] nArr = new N[strArr.length];
        for (int i = 0; i < strArr.length; i++) {
            String str2 = strArr[i];
            if (str2 != null) {
                nArr[i] = N.i(str2);
            } else {
                nArr[i] = null;
            }
        }
        if (enumC1507f == EnumC1507f.SENSITIVE) {
            this.c.p(this.b.Y().j(), str, nArr);
            return this;
        }
        this.c.q(this.b.Y().j(), str, nArr);
        return this;
    }

    public RealmQuery<E> F(String str) {
        this.b.i();
        this.c.r(this.b.Y().j(), str);
        return this;
    }

    public RealmQuery<E> G(String str) {
        this.b.i();
        this.c.s(this.b.Y().j(), str);
        return this;
    }

    public RealmQuery<E> I(String str, Date date) {
        this.b.i();
        this.c.t(this.b.Y().j(), str, N.j(date));
        return this;
    }

    public RealmQuery<E> J(String str, N n, EnumC1507f enumC1507f) {
        this.b.i();
        if (enumC1507f == EnumC1507f.SENSITIVE) {
            this.c.u(this.b.Y().j(), str, n);
            return this;
        }
        this.c.v(this.b.Y().j(), str, n);
        return this;
    }

    public RealmQuery<E> K(String str, String str2) {
        return L(str, str2, EnumC1507f.SENSITIVE);
    }

    public RealmQuery<E> L(String str, String str2, EnumC1507f enumC1507f) {
        this.b.i();
        J(str, N.i(str2), enumC1507f);
        return this;
    }

    public RealmQuery<E> M() {
        this.b.i();
        this.c.w();
        return this;
    }

    public RealmQuery<E> N(String str, EnumC1526i0 enumC1526i0) {
        this.b.i();
        return P(new String[]{str}, new EnumC1526i0[]{enumC1526i0});
    }

    public RealmQuery<E> O(String str, EnumC1526i0 enumC1526i0, String str2, EnumC1526i0 enumC1526i1) {
        this.b.i();
        return P(new String[]{str, str2}, new EnumC1526i0[]{enumC1526i0, enumC1526i1});
    }

    public RealmQuery<E> P(String[] strArr, EnumC1526i0[] enumC1526i0Arr) {
        if (enumC1526i0Arr == null || enumC1526i0Arr.length == 0) {
            throw new IllegalArgumentException("You must provide at least one sort order.");
        }
        if (strArr.length != enumC1526i0Arr.length) {
            throw new IllegalArgumentException("Number of fields and sort orders do not match.");
        }
        this.b.i();
        this.c.z(this.b.Y().j(), strArr, enumC1526i0Arr);
        return this;
    }

    public RealmQuery<E> a() {
        this.b.i();
        this.c.a();
        return this;
    }

    public RealmQuery<E> b() {
        this.b.i();
        this.c.b();
        return this;
    }

    public RealmQuery<E> c(String str, Date date, Date date2) {
        this.b.i();
        this.c.c(this.b.Y().j(), str, N.j(date), N.j(date2));
        return this;
    }

    public RealmQuery<E> d(String str, N n, EnumC1507f enumC1507f) {
        this.b.i();
        if (enumC1507f == EnumC1507f.SENSITIVE) {
            this.c.e(this.b.Y().j(), str, n);
            return this;
        }
        this.c.f(this.b.Y().j(), str, n);
        return this;
    }

    public RealmQuery<E> e(String str, String str2) {
        return f(str, str2, EnumC1507f.SENSITIVE);
    }

    public RealmQuery<E> f(String str, String str2, EnumC1507f enumC1507f) {
        Util.b(str2, "value");
        this.b.i();
        d(str, N.i(str2), enumC1507f);
        return this;
    }

    public long g() {
        this.b.i();
        this.b.c();
        return H().q();
    }

    public RealmQuery<E> l() {
        this.b.i();
        this.c.g();
        return this;
    }

    public RealmQuery<E> m(String str, N n, EnumC1507f enumC1507f) {
        this.b.i();
        if (enumC1507f == EnumC1507f.SENSITIVE) {
            this.c.h(this.b.Y().j(), str, n);
            return this;
        }
        this.c.i(this.b.Y().j(), str, n);
        return this;
    }

    public RealmQuery<E> n(String str, String str2) {
        return o(str, str2, EnumC1507f.SENSITIVE);
    }

    public RealmQuery<E> o(String str, String str2, EnumC1507f enumC1507f) {
        Util.b(str2, "value");
        this.b.i();
        m(str, N.i(str2), enumC1507f);
        return this;
    }

    public RealmQuery<E> p(String str, N n, EnumC1507f enumC1507f) {
        this.b.i();
        if (enumC1507f == EnumC1507f.SENSITIVE) {
            this.c.j(this.b.Y().j(), str, n);
            return this;
        }
        this.c.k(this.b.Y().j(), str, n);
        return this;
    }

    public RealmQuery<E> q(String str, Boolean bool) {
        this.b.i();
        this.c.j(this.b.Y().j(), str, N.f(bool));
        return this;
    }

    public RealmQuery<E> r(String str, Integer num) {
        this.b.i();
        this.c.j(this.b.Y().j(), str, N.g(num));
        return this;
    }

    public RealmQuery<E> s(String str, Long l) {
        this.b.i();
        this.c.j(this.b.Y().j(), str, N.h(l));
        return this;
    }

    public RealmQuery<E> t(String str, String str2) {
        return u(str, str2, EnumC1507f.SENSITIVE);
    }

    public RealmQuery<E> u(String str, String str2, EnumC1507f enumC1507f) {
        this.b.i();
        p(str, N.i(str2), enumC1507f);
        return this;
    }

    public RealmQuery<E> v(String str, Date date) {
        this.b.i();
        this.c.j(this.b.Y().j(), str, N.j(date));
        return this;
    }

    public C1508f0<E> w() {
        this.b.i();
        this.b.c();
        return k(this.c, true);
    }

    public E x() {
        this.b.i();
        this.b.c();
        if (this.g) {
            return null;
        }
        long jY = y();
        if (jY < 0) {
            return null;
        }
        return (E) this.b.R(this.e, this.f, jY);
    }

    public RealmQuery<E> z(String str, Date date) {
        this.b.i();
        this.c.o(this.b.Y().j(), str, N.j(date));
        return this;
    }

    private RealmQuery(AbstractC1477a abstractC1477a, OsList osList, Class<E> cls) {
        this.b = abstractC1477a;
        this.e = cls;
        boolean zD = D(cls);
        this.g = !zD;
        if (zD) {
            AbstractC1502e0 abstractC1502e0K = abstractC1477a.Y().k(cls);
            this.d = abstractC1502e0K;
            this.a = abstractC1502e0K.m();
            this.h = osList;
            this.c = osList.r();
            return;
        }
        throw new UnsupportedOperationException("Queries on primitive lists are not yet supported");
    }

    private RealmQuery(AbstractC1477a abstractC1477a, String str) {
        this.b = abstractC1477a;
        this.f = str;
        this.g = false;
        AbstractC1502e0 abstractC1502e0L = abstractC1477a.Y().l(str);
        this.d = abstractC1502e0L;
        Table tableM = abstractC1502e0L.m();
        this.a = tableM;
        this.c = tableM.T();
        this.h = null;
    }

    private RealmQuery(AbstractC1477a abstractC1477a, OsList osList, String str) {
        this.b = abstractC1477a;
        this.f = str;
        this.g = false;
        AbstractC1502e0 abstractC1502e0L = abstractC1477a.Y().l(str);
        this.d = abstractC1502e0L;
        this.a = abstractC1502e0L.m();
        this.c = osList.r();
        this.h = osList;
    }
}
