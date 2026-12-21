package io.realm.internal;

import io.realm.EnumC3501i0;
import io.realm.N;
import io.realm.P;
import io.realm.internal.objectstore.OsKeyPathMapping;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class TableQuery implements h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f34806e = nativeGetFinalizerPtr();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Table f34807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f34808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final P f34809c = new P();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f34810d = true;

    public TableQuery(g gVar, Table table, long j10) {
        this.f34807a = table;
        this.f34808b = j10;
        gVar.a(this);
    }

    public static String d(String[] strArr, EnumC3501i0[] enumC3501i0Arr) {
        StringBuilder sb2 = new StringBuilder("SORT(");
        String str = "";
        int i10 = 0;
        while (i10 < strArr.length) {
            String str2 = strArr[i10];
            sb2.append(str);
            sb2.append(l(str2));
            sb2.append(" ");
            sb2.append(enumC3501i0Arr[i10] == EnumC3501i0.ASCENDING ? "ASC" : "DESC");
            i10++;
            str = ", ";
        }
        sb2.append(")");
        return sb2.toString();
    }

    private static String l(String str) {
        if (str == null) {
            return null;
        }
        return str.replace(" ", "\\ ");
    }

    private native void nativeBeginGroup(long j10);

    private native void nativeEndGroup(long j10);

    private native long nativeFind(long j10);

    private static native long nativeGetFinalizerPtr();

    private native void nativeOr(long j10);

    private native void nativeRawDescriptor(long j10, String str, long j11);

    private native void nativeRawPredicate(long j10, String str, long[] jArr, long j11);

    private native String nativeValidateQuery(long j10);

    private void x(OsKeyPathMapping osKeyPathMapping, String str) {
        nativeRawDescriptor(this.f34808b, str, osKeyPathMapping != null ? osKeyPathMapping.getNativePtr() : 0L);
    }

    public void A() {
        if (this.f34810d) {
            return;
        }
        String strNativeValidateQuery = nativeValidateQuery(this.f34808b);
        if (!"".equals(strNativeValidateQuery)) {
            throw new UnsupportedOperationException(strNativeValidateQuery);
        }
        this.f34810d = true;
    }

    public TableQuery a() {
        y(null, "FALSEPREDICATE", new long[0]);
        this.f34810d = false;
        return this;
    }

    public TableQuery b() {
        nativeBeginGroup(this.f34808b);
        this.f34810d = false;
        return this;
    }

    public TableQuery c(OsKeyPathMapping osKeyPathMapping, String str, N n10, N n11) {
        this.f34809c.c(this, osKeyPathMapping, "(" + l(str) + " >= $0 AND " + l(str) + " <= $1)", n10, n11);
        this.f34810d = false;
        return this;
    }

    public TableQuery e(OsKeyPathMapping osKeyPathMapping, String str, N n10) {
        this.f34809c.c(this, osKeyPathMapping, l(str) + " CONTAINS $0", n10);
        this.f34810d = false;
        return this;
    }

    public TableQuery f(OsKeyPathMapping osKeyPathMapping, String str, N n10) {
        this.f34809c.c(this, osKeyPathMapping, l(str) + " CONTAINS[c] $0", n10);
        this.f34810d = false;
        return this;
    }

    public TableQuery g() {
        nativeEndGroup(this.f34808b);
        this.f34810d = false;
        return this;
    }

    @Override // io.realm.internal.h
    public long getNativeFinalizerPtr() {
        return f34806e;
    }

    @Override // io.realm.internal.h
    public long getNativePtr() {
        return this.f34808b;
    }

    public TableQuery h(OsKeyPathMapping osKeyPathMapping, String str, N n10) {
        this.f34809c.c(this, osKeyPathMapping, l(str) + " ENDSWITH $0", n10);
        this.f34810d = false;
        return this;
    }

    public TableQuery i(OsKeyPathMapping osKeyPathMapping, String str, N n10) {
        this.f34809c.c(this, osKeyPathMapping, l(str) + " ENDSWITH[c] $0", n10);
        this.f34810d = false;
        return this;
    }

    public TableQuery j(OsKeyPathMapping osKeyPathMapping, String str, N n10) {
        this.f34809c.c(this, osKeyPathMapping, l(str) + " = $0", n10);
        this.f34810d = false;
        return this;
    }

    public TableQuery k(OsKeyPathMapping osKeyPathMapping, String str, N n10) {
        this.f34809c.c(this, osKeyPathMapping, l(str) + " =[c] $0", n10);
        this.f34810d = false;
        return this;
    }

    public long m() {
        A();
        return nativeFind(this.f34808b);
    }

    public Table n() {
        return this.f34807a;
    }

    public TableQuery o(OsKeyPathMapping osKeyPathMapping, String str, N n10) {
        this.f34809c.c(this, osKeyPathMapping, l(str) + " > $0", n10);
        this.f34810d = false;
        return this;
    }

    public TableQuery p(OsKeyPathMapping osKeyPathMapping, String str, N[] nArr) {
        String strL = l(str);
        b();
        int length = nArr.length;
        boolean z10 = true;
        int i10 = 0;
        while (i10 < length) {
            N n10 = nArr[i10];
            if (!z10) {
                w();
            }
            if (n10 == null) {
                s(osKeyPathMapping, strL);
            } else {
                j(osKeyPathMapping, strL, n10);
            }
            i10++;
            z10 = false;
        }
        g();
        this.f34810d = false;
        return this;
    }

    public TableQuery q(OsKeyPathMapping osKeyPathMapping, String str, N[] nArr) {
        String strL = l(str);
        b();
        int length = nArr.length;
        boolean z10 = true;
        int i10 = 0;
        while (i10 < length) {
            N n10 = nArr[i10];
            if (!z10) {
                w();
            }
            if (n10 == null) {
                s(osKeyPathMapping, strL);
            } else {
                k(osKeyPathMapping, strL, n10);
            }
            i10++;
            z10 = false;
        }
        g();
        this.f34810d = false;
        return this;
    }

    public TableQuery r(OsKeyPathMapping osKeyPathMapping, String str) {
        y(osKeyPathMapping, l(str) + " != NULL", new long[0]);
        this.f34810d = false;
        return this;
    }

    public TableQuery s(OsKeyPathMapping osKeyPathMapping, String str) {
        y(osKeyPathMapping, l(str) + " = NULL", new long[0]);
        this.f34810d = false;
        return this;
    }

    public TableQuery t(OsKeyPathMapping osKeyPathMapping, String str, N n10) {
        this.f34809c.c(this, osKeyPathMapping, l(str) + " < $0", n10);
        this.f34810d = false;
        return this;
    }

    public TableQuery u(OsKeyPathMapping osKeyPathMapping, String str, N n10) {
        this.f34809c.c(this, osKeyPathMapping, l(str) + " != $0", n10);
        this.f34810d = false;
        return this;
    }

    public TableQuery v(OsKeyPathMapping osKeyPathMapping, String str, N n10) {
        this.f34809c.c(this, osKeyPathMapping, l(str) + " !=[c] $0", n10);
        this.f34810d = false;
        return this;
    }

    public TableQuery w() {
        nativeOr(this.f34808b);
        this.f34810d = false;
        return this;
    }

    public void y(OsKeyPathMapping osKeyPathMapping, String str, long... jArr) {
        nativeRawPredicate(this.f34808b, str, jArr, osKeyPathMapping != null ? osKeyPathMapping.getNativePtr() : 0L);
    }

    public TableQuery z(OsKeyPathMapping osKeyPathMapping, String[] strArr, EnumC3501i0[] enumC3501i0Arr) {
        x(osKeyPathMapping, d(strArr, enumC3501i0Arr));
        return this;
    }
}
