package q8;

import com.assaabloy.seos.access.apdu.SeosApduFactory;
import h6.q0;
import j7.u0;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class o implements m {
    private static final float[] m = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    private final o0 a;
    private final String b;
    private final h6.c0 c;
    private final w f;
    private b g;
    private long h;
    private String i;
    private u0 j;
    private boolean k;
    private final boolean[] d = new boolean[4];
    private final a e = new a(128);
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
                            h6.t.h("H263Reader", "Unexpected start code value");
                            c();
                        } else {
                            this.d = this.c;
                            this.b = 4;
                        }
                    } else if (i > 31) {
                        h6.t.h("H263Reader", "Unexpected start code value");
                        c();
                    } else {
                        this.b = 3;
                    }
                } else if (i != 181) {
                    h6.t.h("H263Reader", "Unexpected start code value");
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
                    this.d = ((bArr[i4] & SeosApduFactory.INS_RESPONSE) >> 6) == 0;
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
            com.google.common.base.s.y(this.h != -9223372036854775807L);
            if (this.e == 182 && z && this.b) {
                this.a.c(this.h, this.d ? 1 : 0, (int) (j - this.g), i, null);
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
            this.f = new w(178, 128);
            this.c = new h6.c0();
        } else {
            this.f = null;
            this.c = null;
        }
    }

    private static androidx.media3.common.a d(a aVar, int i, String str, String str2) {
        byte[] bArrCopyOf = Arrays.copyOf(aVar.e, aVar.c);
        h6.b0 b0Var = new h6.b0(bArrCopyOf);
        b0Var.s(i);
        b0Var.s(4);
        b0Var.q();
        b0Var.r(8);
        if (b0Var.g()) {
            b0Var.r(4);
            b0Var.r(3);
        }
        int iH = b0Var.h(4);
        float f = 1.0f;
        if (iH == 15) {
            int iH2 = b0Var.h(8);
            int iH3 = b0Var.h(8);
            if (iH3 == 0) {
                h6.t.h("H263Reader", "Invalid aspect ratio");
            } else {
                f = iH2 / iH3;
            }
        } else {
            float[] fArr = m;
            if (iH < fArr.length) {
                f = fArr[iH];
            } else {
                h6.t.h("H263Reader", "Invalid aspect ratio");
            }
        }
        if (b0Var.g()) {
            b0Var.r(2);
            b0Var.r(1);
            if (b0Var.g()) {
                b0Var.r(15);
                b0Var.q();
                b0Var.r(15);
                b0Var.q();
                b0Var.r(15);
                b0Var.q();
                b0Var.r(3);
                b0Var.r(11);
                b0Var.q();
                b0Var.r(15);
                b0Var.q();
            }
        }
        if (b0Var.h(2) != 0) {
            h6.t.h("H263Reader", "Unhandled video object layer shape");
        }
        b0Var.q();
        int iH4 = b0Var.h(16);
        b0Var.q();
        if (b0Var.g()) {
            if (iH4 == 0) {
                h6.t.h("H263Reader", "Invalid vop_increment_time_resolution");
            } else {
                int i2 = 0;
                for (int i3 = iH4 - 1; i3 > 0; i3 >>= 1) {
                    i2++;
                }
                b0Var.r(i2);
            }
        }
        b0Var.q();
        int iH5 = b0Var.h(13);
        b0Var.q();
        int iH6 = b0Var.h(13);
        b0Var.q();
        b0Var.q();
        return new androidx.media3.common.a.b().j0(str).W(str2).y0("video/mp4v-es").F0(iH5).h0(iH6).u0(f).k0(Collections.singletonList(bArrCopyOf)).P();
    }

    @Override // q8.m
    public void a(h6.c0 c0Var) {
        com.google.common.base.s.s(this.g);
        com.google.common.base.s.s(this.j);
        int iG = c0Var.g();
        int iJ = c0Var.j();
        byte[] bArrF = c0Var.f();
        this.h += (long) c0Var.a();
        this.j.e(c0Var, c0Var.a());
        while (true) {
            int iE = i6.g.e(bArrF, iG, iJ, this.d);
            if (iE == iJ) {
                break;
            }
            int i = iE + 3;
            int i2 = c0Var.f()[i] & 255;
            int i3 = iE - iG;
            int i4 = 0;
            if (!this.k) {
                if (i3 > 0) {
                    this.e.a(bArrF, iG, iE);
                }
                if (this.e.b(i2, i3 < 0 ? -i3 : 0)) {
                    u0 u0Var = this.j;
                    a aVar = this.e;
                    u0Var.d(d(aVar, aVar.d, (String) com.google.common.base.s.s(this.i), this.b));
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
                    ((h6.c0) q0.i(this.c)).d0(this.f.d, i6.g.M(wVar2.d, wVar2.e));
                    ((o0) q0.i(this.a)).b(this.l, this.c);
                }
                if (i2 == 178 && c0Var.f()[iE + 2] == 1) {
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

    @Override // q8.m
    public void b(j7.s sVar, l0.d dVar) {
        dVar.a();
        this.i = dVar.b();
        u0 u0VarTrack = sVar.track(dVar.c(), 2);
        this.j = u0VarTrack;
        this.g = new b(u0VarTrack);
        o0 o0Var = this.a;
        if (o0Var != null) {
            o0Var.c(sVar, dVar);
        }
    }

    @Override // q8.m
    public void c(boolean z) {
        com.google.common.base.s.s(this.g);
        if (z) {
            this.g.b(this.h, 0, this.k);
            this.g.d();
        }
    }

    @Override // q8.m
    public void packetStarted(long j, int i) {
        this.l = j;
    }

    @Override // q8.m
    public void seek() {
        i6.g.c(this.d);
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
}
