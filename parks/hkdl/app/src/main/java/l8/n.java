package l8;

import android.util.Pair;
import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
import e7.u0;
import java.util.Arrays;
import java.util.Collections;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class n implements m {
    private static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    private String a;
    private u0 b;
    private final o0 c;
    private final String d;
    private final z5.e0 e;
    private final w f;
    private final boolean[] g;
    private final a h;
    private long i;
    private boolean j;
    private boolean k;
    private long l;
    private long m;
    private long n;
    private long o;
    private boolean p;
    private boolean q;

    private static final class a {
        private static final byte[] e = {0, 0, 1};
        private boolean a;
        public int b;
        public int c;
        public byte[] d;

        public a(int i) {
            this.d = new byte[i];
        }

        public void a(byte[] bArr, int i, int i2) {
            if (this.a) {
                int i3 = i2 - i;
                byte[] bArr2 = this.d;
                int length = bArr2.length;
                int i4 = this.b;
                if (length < i4 + i3) {
                    this.d = Arrays.copyOf(bArr2, (i4 + i3) * 2);
                }
                System.arraycopy(bArr, i, this.d, this.b, i3);
                this.b += i3;
            }
        }

        public boolean b(int i, int i2) {
            if (this.a) {
                int i3 = this.b - i2;
                this.b = i3;
                if (this.c != 0 || i != 181) {
                    this.a = false;
                    return true;
                }
                this.c = i3;
            } else if (i == 179) {
                this.a = true;
            }
            byte[] bArr = e;
            a(bArr, 0, bArr.length);
            return false;
        }

        public void c() {
            this.a = false;
            this.b = 0;
            this.c = 0;
        }
    }

    public n(String str) {
        this(null, str);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0077  */
    /* JADX WARN: Code duplicated, block: B:16:0x007c  */
    /* JADX WARN: Code duplicated, block: B:18:0x008b  */
    /* JADX WARN: Code duplicated, block: B:20:0x009c  */
    private static Pair<androidx.media3.common.a, Long> a(a aVar, String str, String str2) {
        float f;
        int i;
        float f2;
        int i2;
        long j;
        double[] dArr;
        double d;
        int i3;
        int i4;
        byte[] bArrCopyOf = Arrays.copyOf(aVar.d, aVar.b);
        int i5 = bArrCopyOf[4] & 255;
        byte b = bArrCopyOf[5];
        int i10 = (i5 << 4) | ((b & 255) >> 4);
        int i11 = ((b & 15) << 8) | (bArrCopyOf[6] & 255);
        int i12 = (bArrCopyOf[7] & 240) >> 4;
        if (i12 == 2) {
            f = i11 * 4;
            i = i10 * 3;
        } else {
            if (i12 != 3) {
                if (i12 != 4) {
                    f2 = 1.0f;
                } else {
                    f = i11 * 121;
                    i = i10 * 100;
                }
                androidx.media3.common.a aVarP = new androidx.media3.common.a.b().j0(str).W(str2).y0("video/mpeg2").F0(i10).h0(i11).u0(f2).k0(Collections.singletonList(bArrCopyOf)).P();
                i2 = (bArrCopyOf[7] & 15) - 1;
                if (i2 >= 0) {
                    dArr = r;
                    if (i2 < dArr.length) {
                        d = dArr[i2];
                        byte b2 = bArrCopyOf[aVar.c + 9];
                        i3 = (b2 & 96) >> 5;
                        i4 = b2 & 31;
                        if (i3 != i4) {
                            d *= (((double) i3) + 1.0d) / ((double) (i4 + 1));
                        }
                        j = (long) (1000000.0d / d);
                    } else {
                        j = 0;
                    }
                } else {
                    j = 0;
                }
                return Pair.create(aVarP, Long.valueOf(j));
            }
            f = i11 * 16;
            i = i10 * 9;
        }
        f2 = f / i;
        androidx.media3.common.a aVarP2 = new androidx.media3.common.a.b().j0(str).W(str2).y0("video/mpeg2").F0(i10).h0(i11).u0(f2).k0(Collections.singletonList(bArrCopyOf)).P();
        i2 = (bArrCopyOf[7] & 15) - 1;
        if (i2 >= 0) {
            dArr = r;
            if (i2 < dArr.length) {
                d = dArr[i2];
                byte b3 = bArrCopyOf[aVar.c + 9];
                i3 = (b3 & 96) >> 5;
                i4 = b3 & 31;
                if (i3 != i4) {
                    d *= (((double) i3) + 1.0d) / ((double) (i4 + 1));
                }
                j = (long) (1000000.0d / d);
            } else {
                j = 0;
            }
        } else {
            j = 0;
        }
        return Pair.create(aVarP2, Long.valueOf(j));
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0114  */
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
    @Override // l8.m
    public void b(z5.e0 e0Var) {
        boolean z;
        int i;
        com.google.common.base.p.s(this.b);
        int iG = e0Var.g();
        int iJ = e0Var.j();
        byte[] bArrF = e0Var.f();
        this.i += (long) e0Var.a();
        this.b.a(e0Var, e0Var.a());
        while (true) {
            int iE = a6.g.e(bArrF, iG, iJ, this.g);
            if (iE == iJ) {
                break;
            }
            int i2 = iE + 3;
            int i3 = e0Var.f()[i2] & 255;
            int i4 = iE - iG;
            if (!this.k) {
                if (i4 > 0) {
                    this.h.a(bArrF, iG, iE);
                }
                if (this.h.b(i3, i4 < 0 ? -i4 : 0)) {
                    Pair<androidx.media3.common.a, Long> pairA = a(this.h, (String) com.google.common.base.p.s(this.a), this.d);
                    this.b.g((androidx.media3.common.a) pairA.first);
                    this.l = ((Long) pairA.second).longValue();
                    this.k = true;
                }
            }
            w wVar = this.f;
            if (wVar != null) {
                if (i4 > 0) {
                    wVar.a(bArrF, iG, iE);
                    i = 0;
                } else {
                    i = -i4;
                }
                if (this.f.b(i)) {
                    w wVar2 = this.f;
                    ((z5.e0) t0.i(this.e)).d0(this.f.d, a6.g.M(wVar2.d, wVar2.e));
                    ((o0) t0.i(this.c)).b(this.o, this.e);
                }
                if (i3 == 178 && e0Var.f()[iE + 2] == 1) {
                    this.f.e(i3);
                }
            }
            if (i3 == 0 || i3 == 179) {
                int i5 = iJ - iE;
                if (this.q && this.k) {
                    long j = this.o;
                    if (j != -9223372036854775807L) {
                        this.b.b(j, this.p ? 1 : 0, ((int) (this.i - this.n)) - i5, i5, null);
                    }
                }
                if (!this.j || this.q) {
                    this.n = this.i - ((long) i5);
                    long j2 = this.m;
                    if (j2 == -9223372036854775807L) {
                        long j3 = this.o;
                        j2 = j3 != -9223372036854775807L ? j3 + this.l : -9223372036854775807L;
                    }
                    this.o = j2;
                    this.p = false;
                    this.m = -9223372036854775807L;
                    z = true;
                    this.j = true;
                } else {
                    z = true;
                }
                this.q = i3 == 0 ? z : false;
            } else {
                if (i3 == 184) {
                    this.p = true;
                }
                iJ = iJ;
            }
            iJ = iJ;
            iG = i2;
        }
        if (!this.k) {
            this.h.a(bArrF, iG, iJ);
        }
        w wVar3 = this.f;
        if (wVar3 != null) {
            wVar3.a(bArrF, iG, iJ);
        }
    }

    @Override // l8.m
    public void c() {
        a6.g.c(this.g);
        this.h.c();
        w wVar = this.f;
        if (wVar != null) {
            wVar.d();
        }
        this.i = 0L;
        this.j = false;
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override // l8.m
    public void d(long j, int i) {
        this.m = j;
    }

    @Override // l8.m
    public void e(e7.s sVar, l0.d dVar) {
        dVar.a();
        this.a = dVar.b();
        this.b = sVar.d(dVar.c(), 2);
        o0 o0Var = this.c;
        if (o0Var != null) {
            o0Var.c(sVar, dVar);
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
    @Override // l8.m
    public void f(boolean z) {
        com.google.common.base.p.s(this.b);
        if (z) {
            boolean z2 = this.p;
            this.b.b(this.o, z2 ? 1 : 0, (int) (this.i - this.n), 0, null);
        }
    }

    n(o0 o0Var, String str) {
        this.c = o0Var;
        this.d = str;
        this.g = new boolean[4];
        this.h = new a(BmTrackAnimation.TRACK_MOVE_FORWARD);
        if (o0Var != null) {
            this.f = new w(178, BmTrackAnimation.TRACK_MOVE_FORWARD);
            this.e = new z5.e0();
        } else {
            this.f = null;
            this.e = null;
        }
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }
}
