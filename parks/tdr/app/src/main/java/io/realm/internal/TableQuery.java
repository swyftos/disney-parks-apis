package io.realm.internal;

import io.realm.EnumC1526i0;
import io.realm.N;
import io.realm.P;
import io.realm.internal.objectstore.OsKeyPathMapping;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class TableQuery implements h {
    private static final long e = nativeGetFinalizerPtr();
    private final Table a;
    private final long b;
    private final P c = new P();
    private boolean d = true;

    public TableQuery(g gVar, Table table, long j) {
        this.a = table;
        this.b = j;
        gVar.a(this);
    }

    public static String d(String[] strArr, EnumC1526i0[] enumC1526i0Arr) {
        StringBuilder sb = new StringBuilder("SORT(");
        String str = "";
        int i = 0;
        while (i < strArr.length) {
            String str2 = strArr[i];
            sb.append(str);
            sb.append(l(str2));
            sb.append(" ");
            sb.append(enumC1526i0Arr[i] == EnumC1526i0.ASCENDING ? "ASC" : "DESC");
            i++;
            str = ", ";
        }
        sb.append(")");
        return sb.toString();
    }

    private static String l(String str) {
        if (str == null) {
            return null;
        }
        return str.replace(" ", "\\ ");
    }

    private native void nativeBeginGroup(long j);

    private native void nativeEndGroup(long j);

    private native long nativeFind(long j);

    private static native long nativeGetFinalizerPtr();

    private native void nativeOr(long j);

    private native void nativeRawDescriptor(long j, String str, long j2);

    private native void nativeRawPredicate(long j, String str, long[] jArr, long j2);

    private native String nativeValidateQuery(long j);

    private void x(OsKeyPathMapping osKeyPathMapping, String str) {
        nativeRawDescriptor(this.b, str, osKeyPathMapping != null ? osKeyPathMapping.getNativePtr() : 0L);
    }

    public void A() {
        if (this.d) {
            return;
        }
        String strNativeValidateQuery = nativeValidateQuery(this.b);
        if (!"".equals(strNativeValidateQuery)) {
            throw new UnsupportedOperationException(strNativeValidateQuery);
        }
        this.d = true;
    }

    public TableQuery a() {
        y(null, "FALSEPREDICATE", new long[0]);
        this.d = false;
        return this;
    }

    public TableQuery b() {
        nativeBeginGroup(this.b);
        this.d = false;
        return this;
    }

    public TableQuery c(OsKeyPathMapping osKeyPathMapping, String str, N n, N n2) {
        this.c.c(this, osKeyPathMapping, "(" + l(str) + " >= $0 AND " + l(str) + " <= $1)", n, n2);
        this.d = false;
        return this;
    }

    public TableQuery e(OsKeyPathMapping osKeyPathMapping, String str, N n) {
        this.c.c(this, osKeyPathMapping, l(str) + " CONTAINS $0", n);
        this.d = false;
        return this;
    }

    public TableQuery f(OsKeyPathMapping osKeyPathMapping, String str, N n) {
        this.c.c(this, osKeyPathMapping, l(str) + " CONTAINS[c] $0", n);
        this.d = false;
        return this;
    }

    public TableQuery g() {
        nativeEndGroup(this.b);
        this.d = false;
        return this;
    }

    @Override // io.realm.internal.h
    public long getNativeFinalizerPtr() {
        return e;
    }

    @Override // io.realm.internal.h
    public long getNativePtr() {
        return this.b;
    }

    public TableQuery h(OsKeyPathMapping osKeyPathMapping, String str, N n) {
        this.c.c(this, osKeyPathMapping, l(str) + " ENDSWITH $0", n);
        this.d = false;
        return this;
    }

    public TableQuery i(OsKeyPathMapping osKeyPathMapping, String str, N n) {
        this.c.c(this, osKeyPathMapping, l(str) + " ENDSWITH[c] $0", n);
        this.d = false;
        return this;
    }

    public TableQuery j(OsKeyPathMapping osKeyPathMapping, String str, N n) {
        this.c.c(this, osKeyPathMapping, l(str) + " = $0", n);
        this.d = false;
        return this;
    }

    public TableQuery k(OsKeyPathMapping osKeyPathMapping, String str, N n) {
        this.c.c(this, osKeyPathMapping, l(str) + " =[c] $0", n);
        this.d = false;
        return this;
    }

    public long m() {
        A();
        return nativeFind(this.b);
    }

    public Table n() {
        return this.a;
    }

    public TableQuery o(OsKeyPathMapping osKeyPathMapping, String str, N n) {
        this.c.c(this, osKeyPathMapping, l(str) + " > $0", n);
        this.d = false;
        return this;
    }

    public TableQuery p(OsKeyPathMapping osKeyPathMapping, String str, N[] nArr) {
        String strL = l(str);
        b();
        int length = nArr.length;
        boolean z = true;
        int i = 0;
        while (i < length) {
            N n = nArr[i];
            if (!z) {
                w();
            }
            if (n == null) {
                s(osKeyPathMapping, strL);
            } else {
                j(osKeyPathMapping, strL, n);
            }
            i++;
            z = false;
        }
        g();
        this.d = false;
        return this;
    }

    public TableQuery q(OsKeyPathMapping osKeyPathMapping, String str, N[] nArr) {
        String strL = l(str);
        b();
        int length = nArr.length;
        boolean z = true;
        int i = 0;
        while (i < length) {
            N n = nArr[i];
            if (!z) {
                w();
            }
            if (n == null) {
                s(osKeyPathMapping, strL);
            } else {
                k(osKeyPathMapping, strL, n);
            }
            i++;
            z = false;
        }
        g();
        this.d = false;
        return this;
    }

    public TableQuery r(OsKeyPathMapping osKeyPathMapping, String str) {
        y(osKeyPathMapping, l(str) + " != NULL", new long[0]);
        this.d = false;
        return this;
    }

    public TableQuery s(OsKeyPathMapping osKeyPathMapping, String str) {
        y(osKeyPathMapping, l(str) + " = NULL", new long[0]);
        this.d = false;
        return this;
    }

    public TableQuery t(OsKeyPathMapping osKeyPathMapping, String str, N n) {
        this.c.c(this, osKeyPathMapping, l(str) + " < $0", n);
        this.d = false;
        return this;
    }

    public TableQuery u(OsKeyPathMapping osKeyPathMapping, String str, N n) {
        this.c.c(this, osKeyPathMapping, l(str) + " != $0", n);
        this.d = false;
        return this;
    }

    public TableQuery v(OsKeyPathMapping osKeyPathMapping, String str, N n) {
        this.c.c(this, osKeyPathMapping, l(str) + " !=[c] $0", n);
        this.d = false;
        return this;
    }

    public TableQuery w() {
        nativeOr(this.b);
        this.d = false;
        return this;
    }

    public void y(OsKeyPathMapping osKeyPathMapping, String str, long... jArr) {
        nativeRawPredicate(this.b, str, jArr, osKeyPathMapping != null ? osKeyPathMapping.getNativePtr() : 0L);
    }

    public TableQuery z(OsKeyPathMapping osKeyPathMapping, String[] strArr, EnumC1526i0[] enumC1526i0Arr) {
        x(osKeyPathMapping, d(strArr, enumC1526i0Arr));
        return this;
    }
}
