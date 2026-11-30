package com.google.common.collect;

import java.util.Arrays;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
class h1<K> {
    transient Object[] a;
    transient int[] b;
    transient int c;
    transient int d;
    private transient int[] e;
    transient long[] f;
    private transient float g;
    private transient int h;

    class a extends b1.a<K> {
        final K a;
        int b;

        a(int i) {
            this.a = (K) h1.this.a[i];
            this.b = i;
        }

        void a() {
            int i = this.b;
            if (i == -1 || i >= h1.this.C() || !com.google.common.base.l.a(this.a, h1.this.a[this.b])) {
                this.b = h1.this.m(this.a);
            }
        }

        @Override // com.google.common.collect.a1.a
        public int getCount() {
            a();
            int i = this.b;
            if (i == -1) {
                return 0;
            }
            return h1.this.b[i];
        }

        @Override // com.google.common.collect.a1.a
        public K getElement() {
            return this.a;
        }
    }

    h1() {
        n(3, 1.0f);
    }

    private void A(int i) {
        if (this.e.length >= 1073741824) {
            this.h = Integer.MAX_VALUE;
            return;
        }
        int i2 = ((int) (i * this.g)) + 1;
        int[] iArrR = r(i);
        long[] jArr = this.f;
        int length = iArrR.length - 1;
        for (int i3 = 0; i3 < this.c; i3++) {
            int iH = h(jArr[i3]);
            int i4 = iH & length;
            int i5 = iArrR[i4];
            iArrR[i4] = i3;
            jArr[i3] = (((long) iH) << 32) | (((long) i5) & 4294967295L);
        }
        this.h = i2;
        this.e = iArrR;
    }

    private static long D(long j, int i) {
        return (j & (-4294967296L)) | (4294967295L & ((long) i));
    }

    static <K> h1<K> b() {
        return new h1<>();
    }

    static <K> h1<K> c(int i) {
        return new h1<>(i);
    }

    private static int h(long j) {
        return (int) (j >>> 32);
    }

    private static int j(long j) {
        return (int) j;
    }

    private int l() {
        return this.e.length - 1;
    }

    private static long[] q(int i) {
        long[] jArr = new long[i];
        Arrays.fill(jArr, -1L);
        return jArr;
    }

    private static int[] r(int i) {
        int[] iArr = new int[i];
        Arrays.fill(iArr, -1);
        return iArr;
    }

    private int w(Object obj, int i) {
        int iL = l() & i;
        int i2 = this.e[iL];
        if (i2 == -1) {
            return 0;
        }
        int i3 = -1;
        while (true) {
            if (h(this.f[i2]) == i && com.google.common.base.l.a(obj, this.a[i2])) {
                int i4 = this.b[i2];
                if (i3 == -1) {
                    this.e[iL] = j(this.f[i2]);
                } else {
                    long[] jArr = this.f;
                    jArr[i3] = D(jArr[i3], j(jArr[i2]));
                }
                p(i2);
                this.c--;
                this.d++;
                return i4;
            }
            int iJ = j(this.f[i2]);
            if (iJ == -1) {
                return 0;
            }
            i3 = i2;
            i2 = iJ;
        }
    }

    private void z(int i) {
        int length = this.f.length;
        if (i > length) {
            int iMax = Math.max(1, length >>> 1) + length;
            if (iMax < 0) {
                iMax = Integer.MAX_VALUE;
            }
            if (iMax != length) {
                y(iMax);
            }
        }
    }

    void B(int i, int i2) {
        com.google.common.base.p.q(i, this.c);
        this.b[i] = i2;
    }

    int C() {
        return this.c;
    }

    public void a() {
        this.d++;
        Arrays.fill(this.a, 0, this.c, (Object) null);
        Arrays.fill(this.b, 0, this.c, 0);
        Arrays.fill(this.e, -1);
        Arrays.fill(this.f, -1L);
        this.c = 0;
    }

    void d(int i) {
        if (i > this.f.length) {
            y(i);
        }
        if (i >= this.h) {
            A(Math.max(2, Integer.highestOneBit(i - 1) << 1));
        }
    }

    int e() {
        return this.c == 0 ? -1 : 0;
    }

    public int f(Object obj) {
        int iM = m(obj);
        if (iM == -1) {
            return 0;
        }
        return this.b[iM];
    }

    a1.a<K> g(int i) {
        com.google.common.base.p.q(i, this.c);
        return new a(i);
    }

    K i(int i) {
        com.google.common.base.p.q(i, this.c);
        return (K) this.a[i];
    }

    int k(int i) {
        com.google.common.base.p.q(i, this.c);
        return this.b[i];
    }

    int m(Object obj) {
        int iC = f0.c(obj);
        int iJ = this.e[l() & iC];
        while (iJ != -1) {
            long j = this.f[iJ];
            if (h(j) == iC && com.google.common.base.l.a(obj, this.a[iJ])) {
                return iJ;
            }
            iJ = j(j);
        }
        return -1;
    }

    void n(int i, float f) {
        com.google.common.base.p.e(i >= 0, "Initial capacity must be non-negative");
        com.google.common.base.p.e(f > 0.0f, "Illegal load factor");
        int iA = f0.a(i, f);
        this.e = r(iA);
        this.g = f;
        this.a = new Object[i];
        this.b = new int[i];
        this.f = q(i);
        this.h = Math.max(1, (int) (iA * f));
    }

    void o(int i, K k, int i2, int i3) {
        this.f[i] = (((long) i3) << 32) | 4294967295L;
        this.a[i] = k;
        this.b[i] = i2;
    }

    void p(int i) {
        int iC = C() - 1;
        if (i >= iC) {
            this.a[i] = null;
            this.b[i] = 0;
            this.f[i] = -1;
            return;
        }
        Object[] objArr = this.a;
        objArr[i] = objArr[iC];
        int[] iArr = this.b;
        iArr[i] = iArr[iC];
        objArr[iC] = null;
        iArr[iC] = 0;
        long[] jArr = this.f;
        long j = jArr[iC];
        jArr[i] = j;
        jArr[iC] = -1;
        int iH = h(j) & l();
        int[] iArr2 = this.e;
        int i2 = iArr2[iH];
        if (i2 == iC) {
            iArr2[iH] = i;
            return;
        }
        while (true) {
            long j2 = this.f[i2];
            int iJ = j(j2);
            if (iJ == iC) {
                this.f[i2] = D(j2, i);
                return;
            }
            i2 = iJ;
        }
    }

    int s(int i) {
        int i2 = i + 1;
        if (i2 < this.c) {
            return i2;
        }
        return -1;
    }

    int t(int i, int i2) {
        return i - 1;
    }

    public int u(K k, int i) {
        p.c(i, "count");
        long[] jArr = this.f;
        Object[] objArr = this.a;
        int[] iArr = this.b;
        int iC = f0.c(k);
        int iL = l() & iC;
        int i2 = this.c;
        int[] iArr2 = this.e;
        int i3 = iArr2[iL];
        if (i3 == -1) {
            iArr2[iL] = i2;
        } else {
            while (true) {
                long j = jArr[i3];
                if (h(j) == iC && com.google.common.base.l.a(k, objArr[i3])) {
                    int i4 = iArr[i3];
                    iArr[i3] = i;
                    return i4;
                }
                int iJ = j(j);
                if (iJ == -1) {
                    jArr[i3] = D(j, i2);
                    break;
                }
                i3 = iJ;
            }
        }
        if (i2 == Integer.MAX_VALUE) {
            throw new IllegalStateException("Cannot contain more than Integer.MAX_VALUE elements!");
        }
        int i5 = i2 + 1;
        z(i5);
        o(i2, k, i, iC);
        this.c = i5;
        if (i2 >= this.h) {
            A(this.e.length * 2);
        }
        this.d++;
        return 0;
    }

    public int v(Object obj) {
        return w(obj, f0.c(obj));
    }

    int x(int i) {
        return w(this.a[i], h(this.f[i]));
    }

    void y(int i) {
        this.a = Arrays.copyOf(this.a, i);
        this.b = Arrays.copyOf(this.b, i);
        long[] jArr = this.f;
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, i);
        if (i > length) {
            Arrays.fill(jArrCopyOf, length, i, -1L);
        }
        this.f = jArrCopyOf;
    }

    h1(h1<? extends K> h1Var) {
        n(h1Var.C(), 1.0f);
        int iE = h1Var.e();
        while (iE != -1) {
            u(h1Var.i(iE), h1Var.k(iE));
            iE = h1Var.s(iE);
        }
    }

    h1(int i) {
        this(i, 1.0f);
    }

    h1(int i, float f) {
        n(i, f);
    }
}
