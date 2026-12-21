package J1;

import J0.C0889h;
import M0.C1466a;
import M0.C1469d;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p042d1.O;

/* JADX INFO: compiled from: H264Reader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class p implements InterfaceC0906m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final F f4019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f4020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f4021c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f4025g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f4027i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private O f4028j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private b f4029k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f4030l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f4032n;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean[] f4026h = new boolean[3];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final w f4022d = new w(7, 128);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final w f4023e = new w(8, 128);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final w f4024f = new w(6, 128);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f4031m = -9223372036854775807L;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final M0.v f4033o = new M0.v();

    /* JADX INFO: compiled from: H264Reader.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final O f4034a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f4035b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f4036c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final SparseArray<N0.d.c> f4037d = new SparseArray<>();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final SparseArray<N0.d.b> f4038e = new SparseArray<>();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final N0.e f4039f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private byte[] f4040g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f4041h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f4042i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f4043j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f4044k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f4045l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private a f4046m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private a f4047n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f4048o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private long f4049p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private long f4050q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private boolean f4051r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f4052s;

        /* JADX INFO: compiled from: H264Reader.java */
        private static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private boolean f4053a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private boolean f4054b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private N0.d.c f4055c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f4056d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f4057e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private int f4058f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private int f4059g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private boolean f4060h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private boolean f4061i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            private boolean f4062j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private boolean f4063k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            private int f4064l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            private int f4065m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            private int f4066n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            private int f4067o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private int f4068p;

            private a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public boolean c(a aVar) {
                int i10;
                int i11;
                int i12;
                boolean z10;
                if (!this.f4053a) {
                    return false;
                }
                if (!aVar.f4053a) {
                    return true;
                }
                N0.d.c cVar = (N0.d.c) C1466a.i(this.f4055c);
                N0.d.c cVar2 = (N0.d.c) C1466a.i(aVar.f4055c);
                return (this.f4058f == aVar.f4058f && this.f4059g == aVar.f4059g && this.f4060h == aVar.f4060h && (!this.f4061i || !aVar.f4061i || this.f4062j == aVar.f4062j) && (((i10 = this.f4056d) == (i11 = aVar.f4056d) || (i10 != 0 && i11 != 0)) && (((i12 = cVar.f8961n) != 0 || cVar2.f8961n != 0 || (this.f4065m == aVar.f4065m && this.f4066n == aVar.f4066n)) && ((i12 != 1 || cVar2.f8961n != 1 || (this.f4067o == aVar.f4067o && this.f4068p == aVar.f4068p)) && (z10 = this.f4063k) == aVar.f4063k && (!z10 || this.f4064l == aVar.f4064l))))) ? false : true;
            }

            public void b() {
                this.f4054b = false;
                this.f4053a = false;
            }

            public boolean d() {
                if (!this.f4054b) {
                    return false;
                }
                int i10 = this.f4057e;
                return i10 == 7 || i10 == 2;
            }

            public void e(N0.d.c cVar, int i10, int i11, int i12, int i13, boolean z10, boolean z11, boolean z12, boolean z13, int i14, int i15, int i16, int i17, int i18) {
                this.f4055c = cVar;
                this.f4056d = i10;
                this.f4057e = i11;
                this.f4058f = i12;
                this.f4059g = i13;
                this.f4060h = z10;
                this.f4061i = z11;
                this.f4062j = z12;
                this.f4063k = z13;
                this.f4064l = i14;
                this.f4065m = i15;
                this.f4066n = i16;
                this.f4067o = i17;
                this.f4068p = i18;
                this.f4053a = true;
                this.f4054b = true;
            }

            public void f(int i10) {
                this.f4057e = i10;
                this.f4054b = true;
            }
        }

        public b(O o10, boolean z10, boolean z11) {
            this.f4034a = o10;
            this.f4035b = z10;
            this.f4036c = z11;
            this.f4046m = new a();
            this.f4047n = new a();
            byte[] bArr = new byte[128];
            this.f4040g = bArr;
            this.f4039f = new N0.e(bArr, 0, 0);
            h();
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
        private void e(int i10) {
            long j10 = this.f4050q;
            if (j10 == -9223372036854775807L) {
                return;
            }
            boolean z10 = this.f4051r;
            this.f4034a.c(j10, z10 ? 1 : 0, (int) (this.f4043j - this.f4049p), i10, null);
        }

        private void i() {
            boolean zD = this.f4035b ? this.f4047n.d() : this.f4052s;
            boolean z10 = this.f4051r;
            int i10 = this.f4042i;
            boolean z11 = true;
            if (i10 != 5 && (!zD || i10 != 1)) {
                z11 = false;
            }
            this.f4051r = z10 | z11;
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
        public void a(byte[] bArr, int i10, int i11) {
            boolean z10;
            boolean z11;
            boolean zD;
            boolean z12;
            int iH;
            int i12;
            int i13;
            int iG;
            int i14;
            int iG2;
            int iE;
            if (this.f4044k) {
                int i15 = i11 - i10;
                byte[] bArr2 = this.f4040g;
                int length = bArr2.length;
                int i16 = this.f4041h;
                if (length < i16 + i15) {
                    this.f4040g = Arrays.copyOf(bArr2, (i16 + i15) * 2);
                }
                System.arraycopy(bArr, i10, this.f4040g, this.f4041h, i15);
                int i17 = this.f4041h + i15;
                this.f4041h = i17;
                this.f4039f.i(this.f4040g, 0, i17);
                if (this.f4039f.b(8)) {
                    this.f4039f.k();
                    int iE2 = this.f4039f.e(2);
                    this.f4039f.l(5);
                    if (this.f4039f.c()) {
                        this.f4039f.h();
                        if (this.f4039f.c()) {
                            int iH2 = this.f4039f.h();
                            if (!this.f4036c) {
                                this.f4044k = false;
                                this.f4047n.f(iH2);
                                return;
                            }
                            if (this.f4039f.c()) {
                                int iH3 = this.f4039f.h();
                                if (this.f4038e.indexOfKey(iH3) < 0) {
                                    this.f4044k = false;
                                    return;
                                }
                                N0.d.b bVar = this.f4038e.get(iH3);
                                N0.d.c cVar = this.f4037d.get(bVar.f8946b);
                                if (cVar.f8958k) {
                                    if (!this.f4039f.b(2)) {
                                        return;
                                    } else {
                                        this.f4039f.l(2);
                                    }
                                }
                                if (this.f4039f.b(cVar.f8960m)) {
                                    int iE3 = this.f4039f.e(cVar.f8960m);
                                    if (!cVar.f8959l) {
                                        if (this.f4039f.b(1)) {
                                            boolean zD2 = this.f4039f.d();
                                            if (!zD2) {
                                                z10 = zD2;
                                                z11 = false;
                                            } else {
                                                if (!this.f4039f.b(1)) {
                                                    return;
                                                }
                                                z10 = zD2;
                                                z11 = true;
                                                zD = this.f4039f.d();
                                            }
                                            if (this.f4042i == 5) {
                                                z12 = true;
                                            } else {
                                                z12 = false;
                                            }
                                            if (z12) {
                                                iH = 0;
                                            } else if (!this.f4039f.c()) {
                                                return;
                                            } else {
                                                iH = this.f4039f.h();
                                            }
                                            i12 = cVar.f8961n;
                                            if (i12 != 0) {
                                                if (this.f4039f.b(cVar.f8962o)) {
                                                    iE = this.f4039f.e(cVar.f8962o);
                                                    if (bVar.f8947c || z10) {
                                                        i13 = iE;
                                                        iG = 0;
                                                    } else {
                                                        if (!this.f4039f.c()) {
                                                            return;
                                                        }
                                                        iG = this.f4039f.g();
                                                        i13 = iE;
                                                        i14 = 0;
                                                    }
                                                    iG2 = i14;
                                                    this.f4047n.e(cVar, iE2, iH2, iE3, iH3, z10, z11, zD, z12, iH, i13, iG, i14, iG2);
                                                    this.f4044k = false;
                                                }
                                                return;
                                            }
                                            if (i12 == 1 || cVar.f8963p) {
                                                i13 = 0;
                                                iG = 0;
                                            } else {
                                                if (!this.f4039f.c()) {
                                                    return;
                                                }
                                                int iG3 = this.f4039f.g();
                                                if (!bVar.f8947c || z10) {
                                                    i14 = iG3;
                                                    i13 = 0;
                                                    iG = 0;
                                                    iG2 = 0;
                                                } else {
                                                    if (!this.f4039f.c()) {
                                                        return;
                                                    }
                                                    iG2 = this.f4039f.g();
                                                    i14 = iG3;
                                                    i13 = 0;
                                                    iG = 0;
                                                }
                                            }
                                            this.f4047n.e(cVar, iE2, iH2, iE3, iH3, z10, z11, zD, z12, iH, i13, iG, i14, iG2);
                                            this.f4044k = false;
                                            i14 = iG;
                                            iG2 = i14;
                                            this.f4047n.e(cVar, iE2, iH2, iE3, iH3, z10, z11, zD, z12, iH, i13, iG, i14, iG2);
                                            this.f4044k = false;
                                        }
                                        return;
                                    }
                                    z10 = false;
                                    z11 = false;
                                    zD = z11;
                                    if (this.f4042i == 5) {
                                        z12 = true;
                                    } else {
                                        z12 = false;
                                    }
                                    if (z12) {
                                        iH = 0;
                                    } else if (!this.f4039f.c()) {
                                        return;
                                    } else {
                                        iH = this.f4039f.h();
                                    }
                                    i12 = cVar.f8961n;
                                    if (i12 != 0) {
                                        if (i12 == 1) {
                                        }
                                        i13 = 0;
                                        iG = 0;
                                    } else {
                                        if (this.f4039f.b(cVar.f8962o)) {
                                            return;
                                        }
                                        iE = this.f4039f.e(cVar.f8962o);
                                        if (bVar.f8947c) {
                                        }
                                        i13 = iE;
                                        iG = 0;
                                    }
                                    i14 = iG;
                                    iG2 = i14;
                                    this.f4047n.e(cVar, iE2, iH2, iE3, iH3, z10, z11, zD, z12, iH, i13, iG, i14, iG2);
                                    this.f4044k = false;
                                }
                            }
                        }
                    }
                }
            }
        }

        public void b(long j10) {
            i();
            this.f4043j = j10;
            e(0);
            this.f4048o = false;
        }

        public boolean c(long j10, int i10, boolean z10) {
            if (this.f4042i == 9 || (this.f4036c && this.f4047n.c(this.f4046m))) {
                if (z10 && this.f4048o) {
                    e(i10 + ((int) (j10 - this.f4043j)));
                }
                this.f4049p = this.f4043j;
                this.f4050q = this.f4045l;
                this.f4051r = false;
                this.f4048o = true;
            }
            i();
            return this.f4051r;
        }

        public boolean d() {
            return this.f4036c;
        }

        public void f(N0.d.b bVar) {
            this.f4038e.append(bVar.f8945a, bVar);
        }

        public void g(N0.d.c cVar) {
            this.f4037d.append(cVar.f8951d, cVar);
        }

        public void h() {
            this.f4044k = false;
            this.f4048o = false;
            this.f4047n.b();
        }

        public void j(long j10, int i10, long j11, boolean z10) {
            this.f4042i = i10;
            this.f4045l = j11;
            this.f4043j = j10;
            this.f4052s = z10;
            if (!this.f4035b || i10 != 1) {
                if (!this.f4036c) {
                    return;
                }
                if (i10 != 5 && i10 != 1 && i10 != 2) {
                    return;
                }
            }
            a aVar = this.f4046m;
            this.f4046m = this.f4047n;
            this.f4047n = aVar;
            aVar.b();
            this.f4041h = 0;
            this.f4044k = true;
        }
    }

    public p(F f10, boolean z10, boolean z11) {
        this.f4019a = f10;
        this.f4020b = z10;
        this.f4021c = z11;
    }

    @EnsuresNonNull({"output", "sampleReader"})
    private void b() {
        C1466a.i(this.f4028j);
        M0.G.h(this.f4029k);
    }

    @RequiresNonNull({"output", "sampleReader"})
    private void g(long j10, int i10, int i11, long j11) {
        if (!this.f4030l || this.f4029k.d()) {
            this.f4022d.b(i11);
            this.f4023e.b(i11);
            if (this.f4030l) {
                if (this.f4022d.c()) {
                    w wVar = this.f4022d;
                    this.f4029k.g(N0.d.l(wVar.f4168d, 3, wVar.f4169e));
                    this.f4022d.d();
                } else if (this.f4023e.c()) {
                    w wVar2 = this.f4023e;
                    this.f4029k.f(N0.d.j(wVar2.f4168d, 3, wVar2.f4169e));
                    this.f4023e.d();
                }
            } else if (this.f4022d.c() && this.f4023e.c()) {
                ArrayList arrayList = new ArrayList();
                w wVar3 = this.f4022d;
                arrayList.add(Arrays.copyOf(wVar3.f4168d, wVar3.f4169e));
                w wVar4 = this.f4023e;
                arrayList.add(Arrays.copyOf(wVar4.f4168d, wVar4.f4169e));
                w wVar5 = this.f4022d;
                N0.d.c cVarL = N0.d.l(wVar5.f4168d, 3, wVar5.f4169e);
                w wVar6 = this.f4023e;
                N0.d.b bVarJ = N0.d.j(wVar6.f4168d, 3, wVar6.f4169e);
                this.f4028j.f(new J0.r.b().a0(this.f4027i).o0("video/avc").O(C1469d.a(cVarL.f8948a, cVarL.f8949b, cVarL.f8950c)).t0(cVarL.f8953f).Y(cVarL.f8954g).P(new C0889h.b().d(cVarL.f8964q).c(cVarL.f8965r).e(cVarL.f8966s).g(cVarL.f8956i + 8).b(cVarL.f8957j + 8).a()).k0(cVarL.f8955h).b0(arrayList).g0(cVarL.f8967t).K());
                this.f4030l = true;
                this.f4029k.g(cVarL);
                this.f4029k.f(bVarJ);
                this.f4022d.d();
                this.f4023e.d();
            }
        }
        if (this.f4024f.b(i11)) {
            w wVar7 = this.f4024f;
            this.f4033o.S(this.f4024f.f4168d, N0.d.r(wVar7.f4168d, wVar7.f4169e));
            this.f4033o.U(4);
            this.f4019a.a(j11, this.f4033o);
        }
        if (this.f4029k.c(j10, i10, this.f4030l)) {
            this.f4032n = false;
        }
    }

    @RequiresNonNull({"sampleReader"})
    private void h(byte[] bArr, int i10, int i11) {
        if (!this.f4030l || this.f4029k.d()) {
            this.f4022d.a(bArr, i10, i11);
            this.f4023e.a(bArr, i10, i11);
        }
        this.f4024f.a(bArr, i10, i11);
        this.f4029k.a(bArr, i10, i11);
    }

    @RequiresNonNull({"sampleReader"})
    private void i(long j10, int i10, long j11) {
        if (!this.f4030l || this.f4029k.d()) {
            this.f4022d.e(i10);
            this.f4023e.e(i10);
        }
        this.f4024f.e(i10);
        this.f4029k.j(j10, i10, j11, this.f4032n);
    }

    @Override // J1.InterfaceC0906m
    public void a(M0.v vVar) {
        b();
        int iF = vVar.f();
        int iG = vVar.g();
        byte[] bArrE = vVar.e();
        this.f4025g += (long) vVar.a();
        this.f4028j.d(vVar, vVar.a());
        while (true) {
            int iC = N0.d.c(bArrE, iF, iG, this.f4026h);
            if (iC == iG) {
                this.h(bArrE, iF, iG);
                return;
            }
            int iF2 = N0.d.f(bArrE, iC);
            int i10 = iC - iF;
            if (i10 > 0) {
                this.h(bArrE, iF, iC);
            }
            int i11 = iG - iC;
            long j10 = this.f4025g - ((long) i11);
            p pVar = this;
            pVar.g(j10, i11, i10 < 0 ? -i10 : 0, this.f4031m);
            pVar.i(j10, iF2, pVar.f4031m);
            iF = iC + 3;
            this = pVar;
        }
    }

    @Override // J1.InterfaceC0906m
    public void c() {
        this.f4025g = 0L;
        this.f4032n = false;
        this.f4031m = -9223372036854775807L;
        N0.d.a(this.f4026h);
        this.f4022d.d();
        this.f4023e.d();
        this.f4024f.d();
        b bVar = this.f4029k;
        if (bVar != null) {
            bVar.h();
        }
    }

    @Override // J1.InterfaceC0906m
    public void d(boolean z10) {
        b();
        if (z10) {
            this.f4029k.b(this.f4025g);
        }
    }

    @Override // J1.InterfaceC0906m
    public void e(p042d1.r rVar, K.d dVar) {
        dVar.a();
        this.f4027i = dVar.b();
        O oS = rVar.s(dVar.c(), 2);
        this.f4028j = oS;
        this.f4029k = new b(oS, this.f4020b, this.f4021c);
        this.f4019a.b(rVar, dVar);
    }

    @Override // J1.InterfaceC0906m
    public void f(long j10, int i10) {
        this.f4031m = j10;
        this.f4032n |= (i10 & 2) != 0;
    }
}
