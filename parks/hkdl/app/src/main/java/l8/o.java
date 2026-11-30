package l8;

import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
import e7.u0;
import java.util.Arrays;
import java.util.Collections;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class o implements m {
    private static final float[] m = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    private final o0 a;
    private final String b;
    private final z5.e0 c;
    private final w f;
    private b g;
    private long h;
    private String i;
    private u0 j;
    private boolean k;
    private final boolean[] d = new boolean[4];
    private final a e = new a(BmTrackAnimation.TRACK_MOVE_FORWARD);
    private long l = -9223372036854775807L;

    private static final class a {
        private static final byte[] f = {0, 0, 1};
        private boolean a;
        private int b;
        public int c;
        public int d;
        public byte[] e;

        public a(int i) {
            this.e = new byte[i];
        }

        public void a(byte[] bArr, int i, int i2) {
            if (this.a) {
                int i3 = i2 - i;
                byte[] bArr2 = this.e;
                int length = bArr2.length;
                int i4 = this.c;
                if (length < i4 + i3) {
                    this.e = Arrays.copyOf(bArr2, (i4 + i3) * 2);
                }
                System.arraycopy(bArr, i, this.e, this.c, i3);
                this.c += i3;
            }
        }

        public boolean b(int i, int i2) {
            int i3 = this.b;
            if (i3 != 0) {
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 != 3) {
                            if (i3 != 4) {
                                throw new IllegalStateException();
                            }
                            if (i == 179 || i == 181) {
                                this.c -= i2;
                                this.a = false;
                                return true;
                            }
                        } else if ((i & 240) != 32) {
                            z5.v.h("H263Reader", "Unexpected start code value");
                            c();
                        } else {
                            this.d = this.c;
                            this.b = 4;
                        }
                    } else if (i > 31) {
                        z5.v.h("H263Reader", "Unexpected start code value");
                        c();
                    } else {
                        this.b = 3;
                    }
                } else if (i != 181) {
                    z5.v.h("H263Reader", "Unexpected start code value");
                    c();
                } else {
                    this.b = 2;
                }
            } else if (i == 176) {
                this.b = 1;
                this.a = true;
            }
            byte[] bArr = f;
            a(bArr, 0, bArr.length);
            return false;
        }

        public void c() {
            this.a = false;
            this.c = 0;
            this.b = 0;
        }
    }

    private static final class b {
        private final u0 a;
        private boolean b;
        private boolean c;
        private boolean d;
        private int e;
        private int f;
        private long g;
        private long h;

        public b(u0 u0Var) {
            this.a = u0Var;
        }

        public void a(byte[] bArr, int i, int i2) {
            if (this.c) {
                int i3 = this.f;
                int i4 = (i + 1) - i3;
                if (i4 >= i2) {
                    this.f = i3 + (i2 - i);
                } else {
                    this.d = ((bArr[i4] & 192) >> 6) == 0;
                    this.c = false;
                }
            }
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
        public void b(long j, int i, boolean z) {
            com.google.common.base.p.y(this.h != -9223372036854775807L);
            if (this.e == 182 && z && this.b) {
                this.a.b(this.h, this.d ? 1 : 0, (int) (j - this.g), i, null);
            }
            if (this.e != 179) {
                this.g = j;
            }
        }

        public void c(int i, long j) {
            this.e = i;
            this.d = false;
            this.b = i == 182 || i == 179;
            this.c = i == 182;
            this.f = 0;
            this.h = j;
        }

        public void d() {
            this.b = false;
            this.c = false;
            this.d = false;
            this.e = -1;
        }
    }

    o(o0 o0Var, String str) {
        this.a = o0Var;
        this.b = str;
        if (o0Var != null) {
            this.f = new w(178, BmTrackAnimation.TRACK_MOVE_FORWARD);
            this.c = new z5.e0();
        } else {
            this.f = null;
            this.c = null;
        }
    }

    private static androidx.media3.common.a a(a aVar, int i, String str, String str2) {
        byte[] bArrCopyOf = Arrays.copyOf(aVar.e, aVar.c);
        z5.d0 d0Var = new z5.d0(bArrCopyOf);
        d0Var.s(i);
        d0Var.s(4);
        d0Var.q();
        d0Var.r(8);
        if (d0Var.g()) {
            d0Var.r(4);
            d0Var.r(3);
        }
        int iH = d0Var.h(4);
        float f = 1.0f;
        if (iH == 15) {
            int iH2 = d0Var.h(8);
            int iH3 = d0Var.h(8);
            if (iH3 == 0) {
                z5.v.h("H263Reader", "Invalid aspect ratio");
            } else {
                f = iH2 / iH3;
            }
        } else {
            float[] fArr = m;
            if (iH < fArr.length) {
                f = fArr[iH];
            } else {
                z5.v.h("H263Reader", "Invalid aspect ratio");
            }
        }
        if (d0Var.g()) {
            d0Var.r(2);
            d0Var.r(1);
            if (d0Var.g()) {
                d0Var.r(15);
                d0Var.q();
                d0Var.r(15);
                d0Var.q();
                d0Var.r(15);
                d0Var.q();
                d0Var.r(3);
                d0Var.r(11);
                d0Var.q();
                d0Var.r(15);
                d0Var.q();
            }
        }
        if (d0Var.h(2) != 0) {
            z5.v.h("H263Reader", "Unhandled video object layer shape");
        }
        d0Var.q();
        int iH4 = d0Var.h(16);
        d0Var.q();
        if (d0Var.g()) {
            if (iH4 == 0) {
                z5.v.h("H263Reader", "Invalid vop_increment_time_resolution");
            } else {
                int i2 = 0;
                for (int i3 = iH4 - 1; i3 > 0; i3 >>= 1) {
                    i2++;
                }
                d0Var.r(i2);
            }
        }
        d0Var.q();
        int iH5 = d0Var.h(13);
        d0Var.q();
        int iH6 = d0Var.h(13);
        d0Var.q();
        d0Var.q();
        return new androidx.media3.common.a.b().j0(str).W(str2).y0("video/mp4v-es").F0(iH5).h0(iH6).u0(f).k0(Collections.singletonList(bArrCopyOf)).P();
    }

    @Override // l8.m
    public void b(z5.e0 e0Var) {
        com.google.common.base.p.s(this.g);
        com.google.common.base.p.s(this.j);
        int iG = e0Var.g();
        int iJ = e0Var.j();
        byte[] bArrF = e0Var.f();
        this.h += (long) e0Var.a();
        this.j.a(e0Var, e0Var.a());
        while (true) {
            int iE = a6.g.e(bArrF, iG, iJ, this.d);
            if (iE == iJ) {
                break;
            }
            int i = iE + 3;
            int i2 = e0Var.f()[i] & 255;
            int i3 = iE - iG;
            int i4 = 0;
            if (!this.k) {
                if (i3 > 0) {
                    this.e.a(bArrF, iG, iE);
                }
                if (this.e.b(i2, i3 < 0 ? -i3 : 0)) {
                    u0 u0Var = this.j;
                    a aVar = this.e;
                    u0Var.g(a(aVar, aVar.d, (String) com.google.common.base.p.s(this.i), this.b));
                    this.k = true;
                }
            }
            this.g.a(bArrF, iG, iE);
            w wVar = this.f;
            if (wVar != null) {
                if (i3 > 0) {
                    wVar.a(bArrF, iG, iE);
                } else {
                    i4 = -i3;
                }
                if (this.f.b(i4)) {
                    w wVar2 = this.f;
                    ((z5.e0) t0.i(this.c)).d0(this.f.d, a6.g.M(wVar2.d, wVar2.e));
                    ((o0) t0.i(this.a)).b(this.l, this.c);
                }
                if (i2 == 178 && e0Var.f()[iE + 2] == 1) {
                    this.f.e(i2);
                }
            }
            int i5 = iJ - iE;
            this.g.b(this.h - ((long) i5), i5, this.k);
            this.g.c(i2, this.l);
            iG = i;
        }
        if (!this.k) {
            this.e.a(bArrF, iG, iJ);
        }
        this.g.a(bArrF, iG, iJ);
        w wVar3 = this.f;
        if (wVar3 != null) {
            wVar3.a(bArrF, iG, iJ);
        }
    }

    @Override // l8.m
    public void c() {
        a6.g.c(this.d);
        this.e.c();
        b bVar = this.g;
        if (bVar != null) {
            bVar.d();
        }
        w wVar = this.f;
        if (wVar != null) {
            wVar.d();
        }
        this.h = 0L;
        this.l = -9223372036854775807L;
    }

    @Override // l8.m
    public void d(long j, int i) {
        this.l = j;
    }

    @Override // l8.m
    public void e(e7.s sVar, l0.d dVar) {
        dVar.a();
        this.i = dVar.b();
        u0 u0VarD = sVar.d(dVar.c(), 2);
        this.j = u0VarD;
        this.g = new b(u0VarD);
        o0 o0Var = this.a;
        if (o0Var != null) {
            o0Var.c(sVar, dVar);
        }
    }

    @Override // l8.m
    public void f(boolean z) {
        com.google.common.base.p.s(this.g);
        if (z) {
            this.g.b(this.h, 0, this.k);
            this.g.d();
        }
    }
}
