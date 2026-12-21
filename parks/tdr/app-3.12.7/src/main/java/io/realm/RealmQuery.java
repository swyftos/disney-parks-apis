package io.realm;

import io.realm.internal.OsList;
import io.realm.internal.OsResults;
import io.realm.internal.Table;
import io.realm.internal.TableQuery;
import io.realm.internal.Util;
import java.util.Date;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class RealmQuery<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Table f34575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AbstractC3452a f34576b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TableQuery f34577c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AbstractC3477e0 f34578d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Class<E> f34579e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f34580f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f34581g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final io.realm.internal.k f34582h;

    private RealmQuery(M m10, Class<E> cls) {
        this.f34576b = m10;
        this.f34579e = cls;
        boolean zD = D(cls);
        this.f34581g = !zD;
        if (!zD) {
            throw new UnsupportedOperationException("Queries on primitive lists are not yet supported");
        }
        AbstractC3477e0 abstractC3477e0K = m10.W().k(cls);
        this.f34578d = abstractC3477e0K;
        Table tableM = abstractC3477e0K.m();
        this.f34575a = tableM;
        this.f34582h = null;
        this.f34577c = tableM.T();
    }

    private static boolean D(Class<?> cls) {
        return Z.class.isAssignableFrom(cls);
    }

    private boolean E() {
        return this.f34580f != null;
    }

    private OsResults H() {
        this.f34576b.i();
        return k(this.f34577c, false).f34534d;
    }

    static <E extends Z> RealmQuery<E> h(C3549n c3549n, String str) {
        return new RealmQuery<>(c3549n, str);
    }

    static <E extends Z> RealmQuery<E> i(M m10, Class<E> cls) {
        return new RealmQuery<>(m10, cls);
    }

    static <E> RealmQuery<E> j(W<E> w10) {
        return w10.f34641a == null ? new RealmQuery<>(w10.f34644d, w10.t(), w10.f34642b) : new RealmQuery<>(w10.f34644d, w10.t(), w10.f34641a);
    }

    private C3483f0<E> k(TableQuery tableQuery, boolean z10) {
        OsResults osResultsE = OsResults.e(this.f34576b.f34661e, tableQuery);
        C3483f0<E> c3483f0 = E() ? new C3483f0<>(this.f34576b, osResultsE, this.f34580f) : new C3483f0<>(this.f34576b, osResultsE, this.f34579e);
        if (z10) {
            c3483f0.j();
        }
        return c3483f0;
    }

    private long y() {
        return this.f34577c.m();
    }

    public RealmQuery<E> A(String str, Long[] lArr) {
        this.f34576b.i();
        if (lArr == null || lArr.length == 0) {
            a();
            return this;
        }
        N[] nArr = new N[lArr.length];
        for (int i10 = 0; i10 < lArr.length; i10++) {
            nArr[i10] = N.h(lArr[i10]);
        }
        this.f34577c.p(this.f34576b.W().j(), str, nArr);
        return this;
    }

    public RealmQuery<E> B(String str, String[] strArr) {
        return C(str, strArr, EnumC3482f.SENSITIVE);
    }

    public RealmQuery<E> C(String str, String[] strArr, EnumC3482f enumC3482f) {
        this.f34576b.i();
        if (strArr == null || strArr.length == 0) {
            a();
            return this;
        }
        N[] nArr = new N[strArr.length];
        for (int i10 = 0; i10 < strArr.length; i10++) {
            String str2 = strArr[i10];
            if (str2 != null) {
                nArr[i10] = N.i(str2);
            } else {
                nArr[i10] = null;
            }
        }
        if (enumC3482f == EnumC3482f.SENSITIVE) {
            this.f34577c.p(this.f34576b.W().j(), str, nArr);
            return this;
        }
        this.f34577c.q(this.f34576b.W().j(), str, nArr);
        return this;
    }

    public RealmQuery<E> F(String str) {
        this.f34576b.i();
        this.f34577c.r(this.f34576b.W().j(), str);
        return this;
    }

    public RealmQuery<E> G(String str) {
        this.f34576b.i();
        this.f34577c.s(this.f34576b.W().j(), str);
        return this;
    }

    public RealmQuery<E> I(String str, Date date) {
        this.f34576b.i();
        this.f34577c.t(this.f34576b.W().j(), str, N.j(date));
        return this;
    }

    public RealmQuery<E> J(String str, N n10, EnumC3482f enumC3482f) {
        this.f34576b.i();
        if (enumC3482f == EnumC3482f.SENSITIVE) {
            this.f34577c.u(this.f34576b.W().j(), str, n10);
            return this;
        }
        this.f34577c.v(this.f34576b.W().j(), str, n10);
        return this;
    }

    public RealmQuery<E> K(String str, String str2) {
        return L(str, str2, EnumC3482f.SENSITIVE);
    }

    public RealmQuery<E> L(String str, String str2, EnumC3482f enumC3482f) {
        this.f34576b.i();
        J(str, N.i(str2), enumC3482f);
        return this;
    }

    public RealmQuery<E> M() {
        this.f34576b.i();
        this.f34577c.w();
        return this;
    }

    public RealmQuery<E> N(String str, EnumC3501i0 enumC3501i0) {
        this.f34576b.i();
        return P(new String[]{str}, new EnumC3501i0[]{enumC3501i0});
    }

    public RealmQuery<E> O(String str, EnumC3501i0 enumC3501i0, String str2, EnumC3501i0 enumC3501i1) {
        this.f34576b.i();
        return P(new String[]{str, str2}, new EnumC3501i0[]{enumC3501i0, enumC3501i1});
    }

    public RealmQuery<E> P(String[] strArr, EnumC3501i0[] enumC3501i0Arr) {
        if (enumC3501i0Arr == null || enumC3501i0Arr.length == 0) {
            throw new IllegalArgumentException("You must provide at least one sort order.");
        }
        if (strArr.length != enumC3501i0Arr.length) {
            throw new IllegalArgumentException("Number of fields and sort orders do not match.");
        }
        this.f34576b.i();
        this.f34577c.z(this.f34576b.W().j(), strArr, enumC3501i0Arr);
        return this;
    }

    public RealmQuery<E> a() {
        this.f34576b.i();
        this.f34577c.a();
        return this;
    }

    public RealmQuery<E> b() {
        this.f34576b.i();
        this.f34577c.b();
        return this;
    }

    public RealmQuery<E> c(String str, Date date, Date date2) {
        this.f34576b.i();
        this.f34577c.c(this.f34576b.W().j(), str, N.j(date), N.j(date2));
        return this;
    }

    public RealmQuery<E> d(String str, N n10, EnumC3482f enumC3482f) {
        this.f34576b.i();
        if (enumC3482f == EnumC3482f.SENSITIVE) {
            this.f34577c.e(this.f34576b.W().j(), str, n10);
            return this;
        }
        this.f34577c.f(this.f34576b.W().j(), str, n10);
        return this;
    }

    public RealmQuery<E> e(String str, String str2) {
        return f(str, str2, EnumC3482f.SENSITIVE);
    }

    public RealmQuery<E> f(String str, String str2, EnumC3482f enumC3482f) {
        Util.b(str2, "value");
        this.f34576b.i();
        d(str, N.i(str2), enumC3482f);
        return this;
    }

    public long g() {
        this.f34576b.i();
        this.f34576b.c();
        return H().q();
    }

    public RealmQuery<E> l() {
        this.f34576b.i();
        this.f34577c.g();
        return this;
    }

    public RealmQuery<E> m(String str, N n10, EnumC3482f enumC3482f) {
        this.f34576b.i();
        if (enumC3482f == EnumC3482f.SENSITIVE) {
            this.f34577c.h(this.f34576b.W().j(), str, n10);
            return this;
        }
        this.f34577c.i(this.f34576b.W().j(), str, n10);
        return this;
    }

    public RealmQuery<E> n(String str, String str2) {
        return o(str, str2, EnumC3482f.SENSITIVE);
    }

    public RealmQuery<E> o(String str, String str2, EnumC3482f enumC3482f) {
        Util.b(str2, "value");
        this.f34576b.i();
        m(str, N.i(str2), enumC3482f);
        return this;
    }

    public RealmQuery<E> p(String str, N n10, EnumC3482f enumC3482f) {
        this.f34576b.i();
        if (enumC3482f == EnumC3482f.SENSITIVE) {
            this.f34577c.j(this.f34576b.W().j(), str, n10);
            return this;
        }
        this.f34577c.k(this.f34576b.W().j(), str, n10);
        return this;
    }

    public RealmQuery<E> q(String str, Boolean bool) {
        this.f34576b.i();
        this.f34577c.j(this.f34576b.W().j(), str, N.f(bool));
        return this;
    }

    public RealmQuery<E> r(String str, Integer num) {
        this.f34576b.i();
        this.f34577c.j(this.f34576b.W().j(), str, N.g(num));
        return this;
    }

    public RealmQuery<E> s(String str, Long l10) {
        this.f34576b.i();
        this.f34577c.j(this.f34576b.W().j(), str, N.h(l10));
        return this;
    }

    public RealmQuery<E> t(String str, String str2) {
        return u(str, str2, EnumC3482f.SENSITIVE);
    }

    public RealmQuery<E> u(String str, String str2, EnumC3482f enumC3482f) {
        this.f34576b.i();
        p(str, N.i(str2), enumC3482f);
        return this;
    }

    public RealmQuery<E> v(String str, Date date) {
        this.f34576b.i();
        this.f34577c.j(this.f34576b.W().j(), str, N.j(date));
        return this;
    }

    public C3483f0<E> w() {
        this.f34576b.i();
        this.f34576b.c();
        return k(this.f34577c, true);
    }

    public E x() {
        this.f34576b.i();
        this.f34576b.c();
        if (this.f34581g) {
            return null;
        }
        long jY = y();
        if (jY < 0) {
            return null;
        }
        return (E) this.f34576b.S(this.f34579e, this.f34580f, jY);
    }

    public RealmQuery<E> z(String str, Date date) {
        this.f34576b.i();
        this.f34577c.o(this.f34576b.W().j(), str, N.j(date));
        return this;
    }

    private RealmQuery(AbstractC3452a abstractC3452a, OsList osList, Class<E> cls) {
        this.f34576b = abstractC3452a;
        this.f34579e = cls;
        boolean zD = D(cls);
        this.f34581g = !zD;
        if (zD) {
            AbstractC3477e0 abstractC3477e0K = abstractC3452a.W().k(cls);
            this.f34578d = abstractC3477e0K;
            this.f34575a = abstractC3477e0K.m();
            this.f34582h = osList;
            this.f34577c = osList.r();
            return;
        }
        throw new UnsupportedOperationException("Queries on primitive lists are not yet supported");
    }

    private RealmQuery(AbstractC3452a abstractC3452a, String str) {
        this.f34576b = abstractC3452a;
        this.f34580f = str;
        this.f34581g = false;
        AbstractC3477e0 abstractC3477e0L = abstractC3452a.W().l(str);
        this.f34578d = abstractC3477e0L;
        Table tableM = abstractC3477e0L.m();
        this.f34575a = tableM;
        this.f34577c = tableM.T();
        this.f34582h = null;
    }

    private RealmQuery(AbstractC3452a abstractC3452a, OsList osList, String str) {
        this.f34576b = abstractC3452a;
        this.f34580f = str;
        this.f34581g = false;
        AbstractC3477e0 abstractC3477e0L = abstractC3452a.W().l(str);
        this.f34578d = abstractC3477e0L;
        this.f34575a = abstractC3477e0L.m();
        this.f34577c = osList.r();
        this.f34582h = osList;
    }
}
