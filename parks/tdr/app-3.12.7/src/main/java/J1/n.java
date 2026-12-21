package J1;

import M0.C1466a;
import android.util.Pair;
import java.util.Arrays;
import java.util.Collections;
import p042d1.O;

/* JADX INFO: compiled from: H262Reader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class n implements InterfaceC0906m {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final double[] f3971q = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f3972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private O f3973b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final M f3974c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final M0.v f3975d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final w f3976e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean[] f3977f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a f3978g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f3979h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f3980i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f3981j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f3982k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f3983l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f3984m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f3985n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f3986o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f3987p;

    /* JADX INFO: compiled from: H262Reader.java */
    private static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final byte[] f3988e = {0, 0, 1};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f3989a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f3990b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3991c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public byte[] f3992d;

        public a(int i10) {
            this.f3992d = new byte[i10];
        }

        public void a(byte[] bArr, int i10, int i11) {
            if (this.f3989a) {
                int i12 = i11 - i10;
                byte[] bArr2 = this.f3992d;
                int length = bArr2.length;
                int i13 = this.f3990b;
                if (length < i13 + i12) {
                    this.f3992d = Arrays.copyOf(bArr2, (i13 + i12) * 2);
                }
                System.arraycopy(bArr, i10, this.f3992d, this.f3990b, i12);
                this.f3990b += i12;
            }
        }

        public boolean b(int i10, int i11) {
            if (this.f3989a) {
                int i12 = this.f3990b - i11;
                this.f3990b = i12;
                if (this.f3991c != 0 || i10 != 181) {
                    this.f3989a = false;
                    return true;
                }
                this.f3991c = i12;
            } else if (i10 == 179) {
                this.f3989a = true;
            }
            byte[] bArr = f3988e;
            a(bArr, 0, bArr.length);
            return false;
        }

        public void c() {
            this.f3989a = false;
            this.f3990b = 0;
            this.f3991c = 0;
        }
    }

    public n() {
        this(null);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0073  */
    /* JADX WARN: Code duplicated, block: B:16:0x0078  */
    /* JADX WARN: Code duplicated, block: B:18:0x0087  */
    /* JADX WARN: Code duplicated, block: B:20:0x0098  */
    private static Pair<J0.r, Long> b(a aVar, String str) {
        float f10;
        int i10;
        float f11;
        int i11;
        long j10;
        double[] dArr;
        double d10;
        int i12;
        int i13;
        byte[] bArrCopyOf = Arrays.copyOf(aVar.f3992d, aVar.f3990b);
        int i14 = bArrCopyOf[4] & 255;
        byte b10 = bArrCopyOf[5];
        int i15 = (i14 << 4) | ((b10 & 255) >> 4);
        int i16 = ((b10 & 15) << 8) | (bArrCopyOf[6] & 255);
        int i17 = (bArrCopyOf[7] & 240) >> 4;
        if (i17 == 2) {
            f10 = i16 * 4;
            i10 = i15 * 3;
        } else {
            if (i17 != 3) {
                if (i17 != 4) {
                    f11 = 1.0f;
                } else {
                    f10 = i16 * 121;
                    i10 = i15 * 100;
                }
                J0.r rVarK = new J0.r.b().a0(str).o0("video/mpeg2").t0(i15).Y(i16).k0(f11).b0(Collections.singletonList(bArrCopyOf)).K();
                i11 = (bArrCopyOf[7] & 15) - 1;
                if (i11 >= 0) {
                    dArr = f3971q;
                    if (i11 < dArr.length) {
                        d10 = dArr[i11];
                        byte b11 = bArrCopyOf[aVar.f3991c + 9];
                        i12 = (b11 & 96) >> 5;
                        i13 = b11 & 31;
                        if (i12 != i13) {
                            d10 *= (((double) i12) + 1.0d) / ((double) (i13 + 1));
                        }
                        j10 = (long) (1000000.0d / d10);
                    } else {
                        j10 = 0;
                    }
                } else {
                    j10 = 0;
                }
                return Pair.create(rVarK, Long.valueOf(j10));
            }
            f10 = i16 * 16;
            i10 = i15 * 9;
        }
        f11 = f10 / i10;
        J0.r rVarK2 = new J0.r.b().a0(str).o0("video/mpeg2").t0(i15).Y(i16).k0(f11).b0(Collections.singletonList(bArrCopyOf)).K();
        i11 = (bArrCopyOf[7] & 15) - 1;
        if (i11 >= 0) {
            dArr = f3971q;
            if (i11 < dArr.length) {
                d10 = dArr[i11];
                byte b12 = bArrCopyOf[aVar.f3991c + 9];
                i12 = (b12 & 96) >> 5;
                i13 = b12 & 31;
                if (i12 != i13) {
                    d10 *= (((double) i12) + 1.0d) / ((double) (i13 + 1));
                }
                j10 = (long) (1000000.0d / d10);
            } else {
                j10 = 0;
            }
        } else {
            j10 = 0;
        }
        return Pair.create(rVarK2, Long.valueOf(j10));
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0112  */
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
    @Override // J1.InterfaceC0906m
    public void a(M0.v vVar) {
        boolean z10;
        int i10;
        C1466a.i(this.f3973b);
        int iF = vVar.f();
        int iG = vVar.g();
        byte[] bArrE = vVar.e();
        this.f3979h += (long) vVar.a();
        this.f3973b.d(vVar, vVar.a());
        while (true) {
            int iC = N0.d.c(bArrE, iF, iG, this.f3977f);
            if (iC == iG) {
                break;
            }
            int i11 = iC + 3;
            int i12 = vVar.e()[i11] & 255;
            int i13 = iC - iF;
            if (!this.f3981j) {
                if (i13 > 0) {
                    this.f3978g.a(bArrE, iF, iC);
                }
                if (this.f3978g.b(i12, i13 < 0 ? -i13 : 0)) {
                    Pair<J0.r, Long> pairB = b(this.f3978g, (String) C1466a.e(this.f3972a));
                    this.f3973b.f((J0.r) pairB.first);
                    this.f3982k = ((Long) pairB.second).longValue();
                    this.f3981j = true;
                }
            }
            w wVar = this.f3976e;
            if (wVar != null) {
                if (i13 > 0) {
                    wVar.a(bArrE, iF, iC);
                    i10 = 0;
                } else {
                    i10 = -i13;
                }
                if (this.f3976e.b(i10)) {
                    w wVar2 = this.f3976e;
                    ((M0.v) M0.G.h(this.f3975d)).S(this.f3976e.f4168d, N0.d.r(wVar2.f4168d, wVar2.f4169e));
                    ((M) M0.G.h(this.f3974c)).a(this.f3985n, this.f3975d);
                }
                if (i12 == 178 && vVar.e()[iC + 2] == 1) {
                    this.f3976e.e(i12);
                }
            }
            if (i12 == 0 || i12 == 179) {
                int i14 = iG - iC;
                if (this.f3987p && this.f3981j) {
                    long j10 = this.f3985n;
                    if (j10 != -9223372036854775807L) {
                        this.f3973b.c(j10, this.f3986o ? 1 : 0, ((int) (this.f3979h - this.f3984m)) - i14, i14, null);
                    }
                }
                if (!this.f3980i || this.f3987p) {
                    this.f3984m = this.f3979h - ((long) i14);
                    long j11 = this.f3983l;
                    if (j11 == -9223372036854775807L) {
                        long j12 = this.f3985n;
                        j11 = j12 != -9223372036854775807L ? j12 + this.f3982k : -9223372036854775807L;
                    }
                    this.f3985n = j11;
                    this.f3986o = false;
                    this.f3983l = -9223372036854775807L;
                    z10 = true;
                    this.f3980i = true;
                } else {
                    z10 = true;
                }
                this.f3987p = i12 == 0 ? z10 : false;
            } else {
                if (i12 == 184) {
                    this.f3986o = true;
                }
                iG = iG;
            }
            iG = iG;
            iF = i11;
        }
        if (!this.f3981j) {
            this.f3978g.a(bArrE, iF, iG);
        }
        w wVar3 = this.f3976e;
        if (wVar3 != null) {
            wVar3.a(bArrE, iF, iG);
        }
    }

    @Override // J1.InterfaceC0906m
    public void c() {
        N0.d.a(this.f3977f);
        this.f3978g.c();
        w wVar = this.f3976e;
        if (wVar != null) {
            wVar.d();
        }
        this.f3979h = 0L;
        this.f3980i = false;
        this.f3983l = -9223372036854775807L;
        this.f3985n = -9223372036854775807L;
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
    @Override // J1.InterfaceC0906m
    public void d(boolean z10) {
        C1466a.i(this.f3973b);
        if (z10) {
            boolean z11 = this.f3986o;
            this.f3973b.c(this.f3985n, z11 ? 1 : 0, (int) (this.f3979h - this.f3984m), 0, null);
        }
    }

    @Override // J1.InterfaceC0906m
    public void e(p042d1.r rVar, K.d dVar) {
        dVar.a();
        this.f3972a = dVar.b();
        this.f3973b = rVar.s(dVar.c(), 2);
        M m10 = this.f3974c;
        if (m10 != null) {
            m10.b(rVar, dVar);
        }
    }

    @Override // J1.InterfaceC0906m
    public void f(long j10, int i10) {
        this.f3983l = j10;
    }

    n(M m10) {
        this.f3974c = m10;
        this.f3977f = new boolean[4];
        this.f3978g = new a(128);
        if (m10 != null) {
            this.f3976e = new w(178, 128);
            this.f3975d = new M0.v();
        } else {
            this.f3976e = null;
            this.f3975d = null;
        }
        this.f3983l = -9223372036854775807L;
        this.f3985n = -9223372036854775807L;
    }
}
