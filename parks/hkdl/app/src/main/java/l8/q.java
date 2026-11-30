package l8;

import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
import e7.u0;
import java.util.Collections;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class q implements m {
    private final g0 a;
    private final String b;
    private String c;
    private u0 d;
    private a e;
    private boolean f;
    private long m;
    private final boolean[] g = new boolean[3];
    private final w h = new w(32, BmTrackAnimation.TRACK_MOVE_FORWARD);
    private final w i = new w(33, BmTrackAnimation.TRACK_MOVE_FORWARD);
    private final w j = new w(34, BmTrackAnimation.TRACK_MOVE_FORWARD);
    private final w k = new w(39, BmTrackAnimation.TRACK_MOVE_FORWARD);
    private final w l = new w(40, BmTrackAnimation.TRACK_MOVE_FORWARD);
    private long n = -9223372036854775807L;
    private final z5.e0 o = new z5.e0();

    private static final class a {
        private final u0 a;
        private long b;
        private boolean c;
        private int d;
        private long e;
        private boolean f;
        private boolean g;
        private boolean h;
        private boolean i;
        private boolean j;
        private long k;
        private long l;
        private boolean m;

        public a(u0 u0Var) {
            this.a = u0Var;
        }

        private static boolean b(int i) {
            return (32 <= i && i <= 35) || i == 39;
        }

        private static boolean c(int i) {
            return i < 32 || i == 40;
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
            long j = this.l;
            if (j != -9223372036854775807L) {
                long j2 = this.b;
                long j3 = this.k;
                if (j2 == j3) {
                    return;
                }
                int i2 = (int) (j2 - j3);
                this.a.b(j, this.m ? 1 : 0, i2, i, null);
            }
        }

        public void a(long j, int i, boolean z) {
            if (this.j && this.g) {
                this.m = this.c;
                this.j = false;
            } else if (this.h || this.g) {
                if (z && this.i) {
                    d(i + ((int) (j - this.b)));
                }
                this.k = this.b;
                this.l = this.e;
                this.m = this.c;
                this.i = true;
            }
        }

        public void e(byte[] bArr, int i, int i2) {
            if (this.f) {
                int i3 = this.d;
                int i4 = (i + 2) - i3;
                if (i4 >= i2) {
                    this.d = i3 + (i2 - i);
                } else {
                    this.g = (bArr[i4] & 128) != 0;
                    this.f = false;
                }
            }
        }

        public void f() {
            this.f = false;
            this.g = false;
            this.h = false;
            this.i = false;
            this.j = false;
        }

        public void g(long j, int i, int i2, long j2, boolean z) {
            this.g = false;
            this.h = false;
            this.e = j2;
            this.d = 0;
            this.b = j;
            if (!c(i2)) {
                if (this.i && !this.j) {
                    if (z) {
                        d(i);
                    }
                    this.i = false;
                }
                if (b(i2)) {
                    this.h = !this.j;
                    this.j = true;
                }
            }
            boolean z2 = i2 >= 16 && i2 <= 21;
            this.c = z2;
            this.f = z2 || i2 <= 9;
        }
    }

    public q(g0 g0Var, String str) {
        this.a = g0Var;
        this.b = str;
    }

    private void a() {
        com.google.common.base.p.s(this.d);
        t0.i(this.e);
    }

    private void g(long j, int i, int i2, long j2) {
        this.e.a(j, i, this.f);
        if (!this.f) {
            this.h.b(i2);
            this.i.b(i2);
            this.j.b(i2);
            if (this.h.c() && this.i.c() && this.j.c()) {
                androidx.media3.common.a aVarI = i(this.c, this.h, this.i, this.j, this.b);
                this.d.g(aVarI);
                com.google.common.base.p.y(aVarI.q != -1);
                this.a.f(aVarI.q);
                this.f = true;
            }
        }
        if (this.k.b(i2)) {
            w wVar = this.k;
            this.o.d0(this.k.d, a6.g.M(wVar.d, wVar.e));
            this.o.g0(5);
            this.a.c(j2, this.o);
        }
        if (this.l.b(i2)) {
            w wVar2 = this.l;
            this.o.d0(this.l.d, a6.g.M(wVar2.d, wVar2.e));
            this.o.g0(5);
            this.a.c(j2, this.o);
        }
    }

    private void h(byte[] bArr, int i, int i2) {
        this.e.e(bArr, i, i2);
        if (!this.f) {
            this.h.a(bArr, i, i2);
            this.i.a(bArr, i, i2);
            this.j.a(bArr, i, i2);
        }
        this.k.a(bArr, i, i2);
        this.l.a(bArr, i, i2);
    }

    private static androidx.media3.common.a i(String str, w wVar, w wVar2, w wVar3, String str2) {
        int i = wVar.e;
        byte[] bArr = new byte[wVar2.e + i + wVar3.e];
        System.arraycopy(wVar.d, 0, bArr, 0, i);
        System.arraycopy(wVar2.d, 0, bArr, wVar.e, wVar2.e);
        System.arraycopy(wVar3.d, 0, bArr, wVar.e + wVar2.e, wVar3.e);
        a6.g.h hVarV = a6.g.v(wVar2.d, 3, wVar2.e, (a6.g.k) null);
        a6.g.c cVar = hVarV.c;
        return new androidx.media3.common.a.b().j0(str).W(str2).y0("video/hevc").U(cVar != null ? z5.j.i(cVar.a, cVar.b, cVar.c, cVar.d, cVar.e, cVar.f) : null).F0(hVarV.h).h0(hVarV.i).b0(hVarV.j).a0(hVarV.k).V(new x5.g.b().d(hVarV.n).c(hVarV.o).e(hVarV.p).g(hVarV.e + 8).b(hVarV.f + 8).a()).u0(hVarV.l).p0(hVarV.m).q0(hVarV.b + 1).k0(Collections.singletonList(bArr)).P();
    }

    private void j(long j, int i, int i2, long j2) {
        this.e.g(j, i, i2, j2, this.f);
        if (!this.f) {
            this.h.e(i2);
            this.i.e(i2);
            this.j.e(i2);
        }
        this.k.e(i2);
        this.l.e(i2);
    }

    @Override // l8.m
    public void b(z5.e0 e0Var) {
        int i;
        a();
        while (e0Var.a() > 0) {
            int iG = e0Var.g();
            int iJ = e0Var.j();
            byte[] bArrF = e0Var.f();
            this.m += (long) e0Var.a();
            this.d.a(e0Var, e0Var.a());
            while (iG < iJ) {
                int iE = a6.g.e(bArrF, iG, iJ, this.g);
                if (iE == iJ) {
                    h(bArrF, iG, iJ);
                    return;
                }
                int i2 = a6.g.i(bArrF, iE);
                if (iE <= 0 || bArrF[iE - 1] != 0) {
                    i = 3;
                } else {
                    iE--;
                    i = 4;
                }
                int i3 = iE;
                int i4 = i;
                int i5 = i3 - iG;
                if (i5 > 0) {
                    h(bArrF, iG, i3);
                }
                int i10 = iJ - i3;
                long j = this.m - ((long) i10);
                g(j, i10, i5 < 0 ? -i5 : 0, this.n);
                j(j, i10, i2, this.n);
                iG = i3 + i4;
            }
        }
    }

    @Override // l8.m
    public void c() {
        this.m = 0L;
        this.n = -9223372036854775807L;
        a6.g.c(this.g);
        this.h.d();
        this.i.d();
        this.j.d();
        this.k.d();
        this.l.d();
        this.a.b();
        a aVar = this.e;
        if (aVar != null) {
            aVar.f();
        }
    }

    @Override // l8.m
    public void d(long j, int i) {
        this.n = j;
    }

    @Override // l8.m
    public void e(e7.s sVar, l0.d dVar) {
        dVar.a();
        this.c = dVar.b();
        u0 u0VarD = sVar.d(dVar.c(), 2);
        this.d = u0VarD;
        this.e = new a(u0VarD);
        this.a.d(sVar, dVar);
    }

    @Override // l8.m
    public void f(boolean z) {
        a();
        if (z) {
            this.a.e();
            g(this.m, 0, 0, this.n);
            j(this.m, 0, 48, this.n);
        }
    }
}
