package l8;

import android.util.SparseArray;
import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
import e7.u0;
import java.util.ArrayList;
import java.util.Arrays;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class p implements m {
    private final g0 a;
    private final boolean b;
    private final boolean c;
    private final String d;
    private long h;
    private String j;
    private u0 k;
    private b l;
    private boolean m;
    private boolean o;
    private final boolean[] i = new boolean[3];
    private final w e = new w(7, BmTrackAnimation.TRACK_MOVE_FORWARD);
    private final w f = new w(8, BmTrackAnimation.TRACK_MOVE_FORWARD);
    private final w g = new w(6, BmTrackAnimation.TRACK_MOVE_FORWARD);
    private long n = -9223372036854775807L;
    private final z5.e0 p = new z5.e0();

    private static final class b {
        private final u0 a;
        private final boolean b;
        private final boolean c;
        private final SparseArray<a6.g.m> d = new SparseArray<>();
        private final SparseArray<a6.g.l> e = new SparseArray<>();
        private final a6.i f;
        private byte[] g;
        private int h;
        private int i;
        private long j;
        private boolean k;
        private long l;
        private a m;
        private a n;
        private boolean o;
        private long p;
        private long q;
        private boolean r;
        private boolean s;

        private static final class a {
            private boolean a;
            private boolean b;
            private a6.g.m c;
            private int d;
            private int e;
            private int f;
            private int g;
            private boolean h;
            private boolean i;
            private boolean j;
            private boolean k;
            private int l;
            private int m;
            private int n;
            private int o;
            private int p;

            private a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public boolean c(a aVar) {
                int i;
                int i2;
                int i3;
                boolean z;
                if (!this.a) {
                    return false;
                }
                if (!aVar.a) {
                    return true;
                }
                a6.g.m mVar = (a6.g.m) com.google.common.base.p.s(this.c);
                a6.g.m mVar2 = (a6.g.m) com.google.common.base.p.s(aVar.c);
                return (this.f == aVar.f && this.g == aVar.g && this.h == aVar.h && (!this.i || !aVar.i || this.j == aVar.j) && (((i = this.d) == (i2 = aVar.d) || (i != 0 && i2 != 0)) && (((i3 = mVar.n) != 0 || mVar2.n != 0 || (this.m == aVar.m && this.n == aVar.n)) && ((i3 != 1 || mVar2.n != 1 || (this.o == aVar.o && this.p == aVar.p)) && (z = this.k) == aVar.k && (!z || this.l == aVar.l))))) ? false : true;
            }

            public void b() {
                this.b = false;
                this.a = false;
            }

            public boolean d() {
                if (!this.b) {
                    return false;
                }
                int i = this.e;
                return i == 7 || i == 2;
            }

            public void e(a6.g.m mVar, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3, boolean z4, int i5, int i10, int i11, int i12, int i13) {
                this.c = mVar;
                this.d = i;
                this.e = i2;
                this.f = i3;
                this.g = i4;
                this.h = z;
                this.i = z2;
                this.j = z3;
                this.k = z4;
                this.l = i5;
                this.m = i10;
                this.n = i11;
                this.o = i12;
                this.p = i13;
                this.a = true;
                this.b = true;
            }

            public void f(int i) {
                this.e = i;
                this.b = true;
            }
        }

        public b(u0 u0Var, boolean z, boolean z2) {
            this.a = u0Var;
            this.b = z;
            this.c = z2;
            this.m = new a();
            this.n = new a();
            byte[] bArr = new byte[BmTrackAnimation.TRACK_MOVE_FORWARD];
            this.g = bArr;
            this.f = new a6.i(bArr, 0, 0);
            g();
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        private void d(int i) {
            long j = this.q;
            if (j != -9223372036854775807L) {
                long j2 = this.j;
                long j3 = this.p;
                if (j2 == j3) {
                    return;
                }
                int i2 = (int) (j2 - j3);
                this.a.b(j, this.r ? 1 : 0, i2, i, null);
            }
        }

        private void h() {
            boolean zD = this.b ? this.n.d() : this.s;
            boolean z = this.r;
            int i = this.i;
            boolean z2 = true;
            if (i != 5 && (!zD || i != 1)) {
                z2 = false;
            }
            this.r = z | z2;
        }

        /* JADX WARN: Code duplicated, block: B:102:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:103:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:53:0x0109  */
        /* JADX WARN: Code duplicated, block: B:54:0x010c  */
        /* JADX WARN: Code duplicated, block: B:56:0x0110  */
        /* JADX WARN: Code duplicated, block: B:59:0x011a  */
        /* JADX WARN: Code duplicated, block: B:60:0x0123  */
        /* JADX WARN: Code duplicated, block: B:63:0x0129  */
        /* JADX WARN: Code duplicated, block: B:66:0x0134  */
        /* JADX WARN: Code duplicated, block: B:76:0x0161  */
        public void a(byte[] bArr, int i, int i2) {
            boolean z;
            boolean z2;
            boolean zE;
            boolean z3;
            int i3;
            int i4;
            int i5;
            int iH;
            int i10;
            int iH2;
            int iF;
            if (this.k) {
                int i11 = i2 - i;
                byte[] bArr2 = this.g;
                int length = bArr2.length;
                int i12 = this.h;
                if (length < i12 + i11) {
                    this.g = Arrays.copyOf(bArr2, (i12 + i11) * 2);
                }
                System.arraycopy(bArr, i, this.g, this.h, i11);
                int i13 = this.h + i11;
                this.h = i13;
                this.f.j(this.g, 0, i13);
                if (this.f.c(8)) {
                    this.f.l();
                    int iF2 = this.f.f(2);
                    this.f.m(5);
                    if (this.f.d()) {
                        this.f.i();
                        if (this.f.d()) {
                            int i14 = this.f.i();
                            if (!this.c) {
                                this.k = false;
                                this.n.f(i14);
                                return;
                            }
                            if (this.f.d()) {
                                int i15 = this.f.i();
                                if (this.e.indexOfKey(i15) < 0) {
                                    this.k = false;
                                    return;
                                }
                                a6.g.l lVar = this.e.get(i15);
                                a6.g.m mVar = this.d.get(lVar.b);
                                if (mVar.k) {
                                    if (!this.f.c(2)) {
                                        return;
                                    } else {
                                        this.f.m(2);
                                    }
                                }
                                if (this.f.c(mVar.m)) {
                                    int iF3 = this.f.f(mVar.m);
                                    if (!mVar.l) {
                                        if (this.f.c(1)) {
                                            boolean zE2 = this.f.e();
                                            if (!zE2) {
                                                z = zE2;
                                                z2 = false;
                                            } else {
                                                if (!this.f.c(1)) {
                                                    return;
                                                }
                                                z = zE2;
                                                z2 = true;
                                                zE = this.f.e();
                                            }
                                            if (this.i == 5) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            if (z3) {
                                                i3 = 0;
                                            } else if (!this.f.d()) {
                                                return;
                                            } else {
                                                i3 = this.f.i();
                                            }
                                            i4 = mVar.n;
                                            if (i4 != 0) {
                                                if (this.f.c(mVar.o)) {
                                                    iF = this.f.f(mVar.o);
                                                    if (lVar.c || z) {
                                                        i5 = iF;
                                                        iH = 0;
                                                    } else {
                                                        if (!this.f.d()) {
                                                            return;
                                                        }
                                                        iH = this.f.h();
                                                        i5 = iF;
                                                        i10 = 0;
                                                    }
                                                    iH2 = i10;
                                                    this.n.e(mVar, iF2, i14, iF3, i15, z, z2, zE, z3, i3, i5, iH, i10, iH2);
                                                    this.k = false;
                                                }
                                                return;
                                            }
                                            if (i4 == 1 || mVar.p) {
                                                i5 = 0;
                                                iH = 0;
                                            } else {
                                                if (!this.f.d()) {
                                                    return;
                                                }
                                                int iH3 = this.f.h();
                                                if (!lVar.c || z) {
                                                    i10 = iH3;
                                                    i5 = 0;
                                                    iH = 0;
                                                    iH2 = 0;
                                                } else {
                                                    if (!this.f.d()) {
                                                        return;
                                                    }
                                                    iH2 = this.f.h();
                                                    i10 = iH3;
                                                    i5 = 0;
                                                    iH = 0;
                                                }
                                            }
                                            this.n.e(mVar, iF2, i14, iF3, i15, z, z2, zE, z3, i3, i5, iH, i10, iH2);
                                            this.k = false;
                                            i10 = iH;
                                            iH2 = i10;
                                            this.n.e(mVar, iF2, i14, iF3, i15, z, z2, zE, z3, i3, i5, iH, i10, iH2);
                                            this.k = false;
                                        }
                                        return;
                                    }
                                    z = false;
                                    z2 = false;
                                    zE = z2;
                                    if (this.i == 5) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (z3) {
                                        i3 = 0;
                                    } else if (!this.f.d()) {
                                        return;
                                    } else {
                                        i3 = this.f.i();
                                    }
                                    i4 = mVar.n;
                                    if (i4 != 0) {
                                        if (i4 == 1) {
                                        }
                                        i5 = 0;
                                        iH = 0;
                                    } else {
                                        if (this.f.c(mVar.o)) {
                                            return;
                                        }
                                        iF = this.f.f(mVar.o);
                                        if (lVar.c) {
                                        }
                                        i5 = iF;
                                        iH = 0;
                                    }
                                    i10 = iH;
                                    iH2 = i10;
                                    this.n.e(mVar, iF2, i14, iF3, i15, z, z2, zE, z3, i3, i5, iH, i10, iH2);
                                    this.k = false;
                                }
                            }
                        }
                    }
                }
            }
        }

        public boolean b(long j, int i, boolean z) {
            if (this.i == 9 || (this.c && this.n.c(this.m))) {
                if (z && this.o) {
                    d(i + ((int) (j - this.j)));
                }
                this.p = this.j;
                this.q = this.l;
                this.r = false;
                this.o = true;
            }
            h();
            this.i = 24;
            return this.r;
        }

        public boolean c() {
            return this.c;
        }

        public void e(a6.g.l lVar) {
            this.e.append(lVar.a, lVar);
        }

        public void f(a6.g.m mVar) {
            this.d.append(mVar.d, mVar);
        }

        public void g() {
            this.k = false;
            this.o = false;
            this.n.b();
        }

        public void i(long j, int i, long j2, boolean z) {
            this.i = i;
            this.l = j2;
            this.j = j;
            this.s = z;
            if (!this.b || i != 1) {
                if (!this.c) {
                    return;
                }
                if (i != 5 && i != 1 && i != 2) {
                    return;
                }
            }
            a aVar = this.m;
            this.m = this.n;
            this.n = aVar;
            aVar.b();
            this.h = 0;
            this.k = true;
        }
    }

    public p(g0 g0Var, boolean z, boolean z2, String str) {
        this.a = g0Var;
        this.b = z;
        this.c = z2;
        this.d = str;
    }

    private void a() {
        com.google.common.base.p.s(this.k);
        t0.i(this.l);
    }

    private void g(long j, int i, int i2, long j2) {
        if (!this.m || this.l.c()) {
            this.e.b(i2);
            this.f.b(i2);
            if (this.m) {
                if (this.e.c()) {
                    w wVar = this.e;
                    a6.g.m mVarD = a6.g.D(wVar.d, 3, wVar.e);
                    this.a.f(mVarD.t);
                    this.l.f(mVarD);
                    this.e.d();
                } else if (this.f.c()) {
                    w wVar2 = this.f;
                    this.l.e(a6.g.B(wVar2.d, 3, wVar2.e));
                    this.f.d();
                }
            } else if (this.e.c() && this.f.c()) {
                ArrayList arrayList = new ArrayList();
                w wVar3 = this.e;
                arrayList.add(Arrays.copyOf(wVar3.d, wVar3.e));
                w wVar4 = this.f;
                arrayList.add(Arrays.copyOf(wVar4.d, wVar4.e));
                w wVar5 = this.e;
                a6.g.m mVarD2 = a6.g.D(wVar5.d, 3, wVar5.e);
                w wVar6 = this.f;
                a6.g.l lVarB = a6.g.B(wVar6.d, 3, wVar6.e);
                this.k.g(new androidx.media3.common.a.b().j0(this.j).W(this.d).y0("video/avc").U(z5.j.g(mVarD2.a, mVarD2.b, mVarD2.c)).F0(mVarD2.f).h0(mVarD2.g).V(new x5.g.b().d(mVarD2.q).c(mVarD2.r).e(mVarD2.s).g(mVarD2.i + 8).b(mVarD2.j + 8).a()).u0(mVarD2.h).k0(arrayList).p0(mVarD2.t).P());
                this.m = true;
                this.a.f(mVarD2.t);
                this.l.f(mVarD2);
                this.l.e(lVarB);
                this.e.d();
                this.f.d();
            }
        }
        if (this.g.b(i2)) {
            w wVar7 = this.g;
            this.p.d0(this.g.d, a6.g.M(wVar7.d, wVar7.e));
            this.p.f0(4);
            this.a.c(j2, this.p);
        }
        if (this.l.b(j, i, this.m)) {
            this.o = false;
        }
    }

    private void h(byte[] bArr, int i, int i2) {
        if (!this.m || this.l.c()) {
            this.e.a(bArr, i, i2);
            this.f.a(bArr, i, i2);
        }
        this.g.a(bArr, i, i2);
        this.l.a(bArr, i, i2);
    }

    private void i(long j, int i, long j2) {
        if (!this.m || this.l.c()) {
            this.e.e(i);
            this.f.e(i);
        }
        this.g.e(i);
        this.l.i(j, i, j2, this.o);
    }

    @Override // l8.m
    public void b(z5.e0 e0Var) {
        int i;
        a();
        int iG = e0Var.g();
        int iJ = e0Var.j();
        byte[] bArrF = e0Var.f();
        this.h += (long) e0Var.a();
        this.k.a(e0Var, e0Var.a());
        while (true) {
            int iE = a6.g.e(bArrF, iG, iJ, this.i);
            if (iE == iJ) {
                h(bArrF, iG, iJ);
                return;
            }
            int iK = a6.g.k(bArrF, iE);
            if (iE <= 0 || bArrF[iE - 1] != 0) {
                i = 3;
            } else {
                iE--;
                i = 4;
            }
            int i2 = iE;
            int i3 = i;
            int i4 = i2 - iG;
            if (i4 > 0) {
                h(bArrF, iG, i2);
            }
            int i5 = iJ - i2;
            long j = this.h - ((long) i5);
            g(j, i5, i4 < 0 ? -i4 : 0, this.n);
            i(j, iK, this.n);
            iG = i2 + i3;
        }
    }

    @Override // l8.m
    public void c() {
        this.h = 0L;
        this.o = false;
        this.n = -9223372036854775807L;
        a6.g.c(this.i);
        this.e.d();
        this.f.d();
        this.g.d();
        this.a.b();
        b bVar = this.l;
        if (bVar != null) {
            bVar.g();
        }
    }

    @Override // l8.m
    public void d(long j, int i) {
        this.n = j;
        this.o |= (i & 2) != 0;
    }

    @Override // l8.m
    public void e(e7.s sVar, l0.d dVar) {
        dVar.a();
        this.j = dVar.b();
        u0 u0VarD = sVar.d(dVar.c(), 2);
        this.k = u0VarD;
        this.l = new b(u0VarD, this.b, this.c);
        this.a.d(sVar, dVar);
    }

    @Override // l8.m
    public void f(boolean z) {
        a();
        if (z) {
            this.a.e();
            g(this.h, 0, 0, this.n);
            i(this.h, 9, this.n);
            g(this.h, 0, 0, this.n);
        }
    }
}
