package K1;

import K0.C0401h;
import N0.C0574a;
import N0.C0577d;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p023e1.O;

/* JADX INFO: compiled from: H264Reader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class p implements InterfaceC0418m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final F f2464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f2465b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f2466c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f2470g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f2472i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private O f2473j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private b f2474k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f2475l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f2477n;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean[] f2471h = new boolean[3];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final w f2467d = new w(7, 128);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final w f2468e = new w(8, 128);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final w f2469f = new w(6, 128);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f2476m = -9223372036854775807L;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final N0.v f2478o = new N0.v();

    /* JADX INFO: compiled from: H264Reader.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final O f2479a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f2480b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f2481c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final SparseArray<O0.d.c> f2482d = new SparseArray<>();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final SparseArray<O0.d.b> f2483e = new SparseArray<>();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final O0.e f2484f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private byte[] f2485g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f2486h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f2487i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f2488j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f2489k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f2490l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private a f2491m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private a f2492n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f2493o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private long f2494p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private long f2495q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private boolean f2496r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f2497s;

        /* JADX INFO: compiled from: H264Reader.java */
        private static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private boolean f2498a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private boolean f2499b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private O0.d.c f2500c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f2501d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f2502e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private int f2503f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private int f2504g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private boolean f2505h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private boolean f2506i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            private boolean f2507j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private boolean f2508k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            private int f2509l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            private int f2510m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            private int f2511n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            private int f2512o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private int f2513p;

            private a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public boolean c(a aVar) {
                int i5;
                int i6;
                int i7;
                boolean z4;
                if (!this.f2498a) {
                    return false;
                }
                if (!aVar.f2498a) {
                    return true;
                }
                O0.d.c cVar = (O0.d.c) C0574a.i(this.f2500c);
                O0.d.c cVar2 = (O0.d.c) C0574a.i(aVar.f2500c);
                return (this.f2503f == aVar.f2503f && this.f2504g == aVar.f2504g && this.f2505h == aVar.f2505h && (!this.f2506i || !aVar.f2506i || this.f2507j == aVar.f2507j) && (((i5 = this.f2501d) == (i6 = aVar.f2501d) || (i5 != 0 && i6 != 0)) && (((i7 = cVar.f3323n) != 0 || cVar2.f3323n != 0 || (this.f2510m == aVar.f2510m && this.f2511n == aVar.f2511n)) && ((i7 != 1 || cVar2.f3323n != 1 || (this.f2512o == aVar.f2512o && this.f2513p == aVar.f2513p)) && (z4 = this.f2508k) == aVar.f2508k && (!z4 || this.f2509l == aVar.f2509l))))) ? false : true;
            }

            public void b() {
                this.f2499b = false;
                this.f2498a = false;
            }

            public boolean d() {
                if (!this.f2499b) {
                    return false;
                }
                int i5 = this.f2502e;
                return i5 == 7 || i5 == 2;
            }

            public void e(O0.d.c cVar, int i5, int i6, int i7, int i8, boolean z4, boolean z5, boolean z6, boolean z7, int i9, int i10, int i11, int i12, int i13) {
                this.f2500c = cVar;
                this.f2501d = i5;
                this.f2502e = i6;
                this.f2503f = i7;
                this.f2504g = i8;
                this.f2505h = z4;
                this.f2506i = z5;
                this.f2507j = z6;
                this.f2508k = z7;
                this.f2509l = i9;
                this.f2510m = i10;
                this.f2511n = i11;
                this.f2512o = i12;
                this.f2513p = i13;
                this.f2498a = true;
                this.f2499b = true;
            }

            public void f(int i5) {
                this.f2502e = i5;
                this.f2499b = true;
            }
        }

        public b(O o5, boolean z4, boolean z5) {
            this.f2479a = o5;
            this.f2480b = z4;
            this.f2481c = z5;
            this.f2491m = new a();
            this.f2492n = new a();
            byte[] bArr = new byte[128];
            this.f2485g = bArr;
            this.f2484f = new O0.e(bArr, 0, 0);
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
        private void e(int i5) {
            long j5 = this.f2495q;
            if (j5 == -9223372036854775807L) {
                return;
            }
            boolean z4 = this.f2496r;
            this.f2479a.b(j5, z4 ? 1 : 0, (int) (this.f2488j - this.f2494p), i5, null);
        }

        private void i() {
            boolean zD = this.f2480b ? this.f2492n.d() : this.f2497s;
            boolean z4 = this.f2496r;
            int i5 = this.f2487i;
            boolean z5 = true;
            if (i5 != 5 && (!zD || i5 != 1)) {
                z5 = false;
            }
            this.f2496r = z4 | z5;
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
        public void a(byte[] bArr, int i5, int i6) {
            boolean z4;
            boolean z5;
            boolean zD;
            boolean z6;
            int iH;
            int i7;
            int i8;
            int iG;
            int i9;
            int iG2;
            int iE;
            if (this.f2489k) {
                int i10 = i6 - i5;
                byte[] bArr2 = this.f2485g;
                int length = bArr2.length;
                int i11 = this.f2486h;
                if (length < i11 + i10) {
                    this.f2485g = Arrays.copyOf(bArr2, (i11 + i10) * 2);
                }
                System.arraycopy(bArr, i5, this.f2485g, this.f2486h, i10);
                int i12 = this.f2486h + i10;
                this.f2486h = i12;
                this.f2484f.i(this.f2485g, 0, i12);
                if (this.f2484f.b(8)) {
                    this.f2484f.k();
                    int iE2 = this.f2484f.e(2);
                    this.f2484f.l(5);
                    if (this.f2484f.c()) {
                        this.f2484f.h();
                        if (this.f2484f.c()) {
                            int iH2 = this.f2484f.h();
                            if (!this.f2481c) {
                                this.f2489k = false;
                                this.f2492n.f(iH2);
                                return;
                            }
                            if (this.f2484f.c()) {
                                int iH3 = this.f2484f.h();
                                if (this.f2483e.indexOfKey(iH3) < 0) {
                                    this.f2489k = false;
                                    return;
                                }
                                O0.d.b bVar = this.f2483e.get(iH3);
                                O0.d.c cVar = this.f2482d.get(bVar.f3308b);
                                if (cVar.f3320k) {
                                    if (!this.f2484f.b(2)) {
                                        return;
                                    } else {
                                        this.f2484f.l(2);
                                    }
                                }
                                if (this.f2484f.b(cVar.f3322m)) {
                                    int iE3 = this.f2484f.e(cVar.f3322m);
                                    if (!cVar.f3321l) {
                                        if (this.f2484f.b(1)) {
                                            boolean zD2 = this.f2484f.d();
                                            if (!zD2) {
                                                z4 = zD2;
                                                z5 = false;
                                            } else {
                                                if (!this.f2484f.b(1)) {
                                                    return;
                                                }
                                                z4 = zD2;
                                                z5 = true;
                                                zD = this.f2484f.d();
                                            }
                                            if (this.f2487i == 5) {
                                                z6 = true;
                                            } else {
                                                z6 = false;
                                            }
                                            if (z6) {
                                                iH = 0;
                                            } else if (!this.f2484f.c()) {
                                                return;
                                            } else {
                                                iH = this.f2484f.h();
                                            }
                                            i7 = cVar.f3323n;
                                            if (i7 != 0) {
                                                if (this.f2484f.b(cVar.f3324o)) {
                                                    iE = this.f2484f.e(cVar.f3324o);
                                                    if (bVar.f3309c || z4) {
                                                        i8 = iE;
                                                        iG = 0;
                                                    } else {
                                                        if (!this.f2484f.c()) {
                                                            return;
                                                        }
                                                        iG = this.f2484f.g();
                                                        i8 = iE;
                                                        i9 = 0;
                                                    }
                                                    iG2 = i9;
                                                    this.f2492n.e(cVar, iE2, iH2, iE3, iH3, z4, z5, zD, z6, iH, i8, iG, i9, iG2);
                                                    this.f2489k = false;
                                                }
                                                return;
                                            }
                                            if (i7 == 1 || cVar.f3325p) {
                                                i8 = 0;
                                                iG = 0;
                                            } else {
                                                if (!this.f2484f.c()) {
                                                    return;
                                                }
                                                int iG3 = this.f2484f.g();
                                                if (!bVar.f3309c || z4) {
                                                    i9 = iG3;
                                                    i8 = 0;
                                                    iG = 0;
                                                    iG2 = 0;
                                                } else {
                                                    if (!this.f2484f.c()) {
                                                        return;
                                                    }
                                                    iG2 = this.f2484f.g();
                                                    i9 = iG3;
                                                    i8 = 0;
                                                    iG = 0;
                                                }
                                            }
                                            this.f2492n.e(cVar, iE2, iH2, iE3, iH3, z4, z5, zD, z6, iH, i8, iG, i9, iG2);
                                            this.f2489k = false;
                                            i9 = iG;
                                            iG2 = i9;
                                            this.f2492n.e(cVar, iE2, iH2, iE3, iH3, z4, z5, zD, z6, iH, i8, iG, i9, iG2);
                                            this.f2489k = false;
                                        }
                                        return;
                                    }
                                    z4 = false;
                                    z5 = false;
                                    zD = z5;
                                    if (this.f2487i == 5) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    if (z6) {
                                        iH = 0;
                                    } else if (!this.f2484f.c()) {
                                        return;
                                    } else {
                                        iH = this.f2484f.h();
                                    }
                                    i7 = cVar.f3323n;
                                    if (i7 != 0) {
                                        if (i7 == 1) {
                                        }
                                        i8 = 0;
                                        iG = 0;
                                    } else {
                                        if (this.f2484f.b(cVar.f3324o)) {
                                            return;
                                        }
                                        iE = this.f2484f.e(cVar.f3324o);
                                        if (bVar.f3309c) {
                                        }
                                        i8 = iE;
                                        iG = 0;
                                    }
                                    i9 = iG;
                                    iG2 = i9;
                                    this.f2492n.e(cVar, iE2, iH2, iE3, iH3, z4, z5, zD, z6, iH, i8, iG, i9, iG2);
                                    this.f2489k = false;
                                }
                            }
                        }
                    }
                }
            }
        }

        public void b(long j5) {
            i();
            this.f2488j = j5;
            e(0);
            this.f2493o = false;
        }

        public boolean c(long j5, int i5, boolean z4) {
            if (this.f2487i == 9 || (this.f2481c && this.f2492n.c(this.f2491m))) {
                if (z4 && this.f2493o) {
                    e(i5 + ((int) (j5 - this.f2488j)));
                }
                this.f2494p = this.f2488j;
                this.f2495q = this.f2490l;
                this.f2496r = false;
                this.f2493o = true;
            }
            i();
            return this.f2496r;
        }

        public boolean d() {
            return this.f2481c;
        }

        public void f(O0.d.b bVar) {
            this.f2483e.append(bVar.f3307a, bVar);
        }

        public void g(O0.d.c cVar) {
            this.f2482d.append(cVar.f3313d, cVar);
        }

        public void h() {
            this.f2489k = false;
            this.f2493o = false;
            this.f2492n.b();
        }

        public void j(long j5, int i5, long j6, boolean z4) {
            this.f2487i = i5;
            this.f2490l = j6;
            this.f2488j = j5;
            this.f2497s = z4;
            if (!this.f2480b || i5 != 1) {
                if (!this.f2481c) {
                    return;
                }
                if (i5 != 5 && i5 != 1 && i5 != 2) {
                    return;
                }
            }
            a aVar = this.f2491m;
            this.f2491m = this.f2492n;
            this.f2492n = aVar;
            aVar.b();
            this.f2486h = 0;
            this.f2489k = true;
        }
    }

    public p(F f5, boolean z4, boolean z5) {
        this.f2464a = f5;
        this.f2465b = z4;
        this.f2466c = z5;
    }

    @EnsuresNonNull({"output", "sampleReader"})
    private void a() {
        C0574a.i(this.f2473j);
        N0.G.h(this.f2474k);
    }

    @RequiresNonNull({"output", "sampleReader"})
    private void g(long j5, int i5, int i6, long j6) {
        if (!this.f2475l || this.f2474k.d()) {
            this.f2467d.b(i6);
            this.f2468e.b(i6);
            if (this.f2475l) {
                if (this.f2467d.c()) {
                    w wVar = this.f2467d;
                    this.f2474k.g(O0.d.l(wVar.f2613d, 3, wVar.f2614e));
                    this.f2467d.d();
                } else if (this.f2468e.c()) {
                    w wVar2 = this.f2468e;
                    this.f2474k.f(O0.d.j(wVar2.f2613d, 3, wVar2.f2614e));
                    this.f2468e.d();
                }
            } else if (this.f2467d.c() && this.f2468e.c()) {
                ArrayList arrayList = new ArrayList();
                w wVar3 = this.f2467d;
                arrayList.add(Arrays.copyOf(wVar3.f2613d, wVar3.f2614e));
                w wVar4 = this.f2468e;
                arrayList.add(Arrays.copyOf(wVar4.f2613d, wVar4.f2614e));
                w wVar5 = this.f2467d;
                O0.d.c cVarL = O0.d.l(wVar5.f2613d, 3, wVar5.f2614e);
                w wVar6 = this.f2468e;
                O0.d.b bVarJ = O0.d.j(wVar6.f2613d, 3, wVar6.f2614e);
                this.f2473j.a(new K0.r.b().a0(this.f2472i).o0("video/avc").O(C0577d.a(cVarL.f3310a, cVarL.f3311b, cVarL.f3312c)).t0(cVarL.f3315f).Y(cVarL.f3316g).P(new C0401h.b().d(cVarL.f3326q).c(cVarL.f3327r).e(cVarL.f3328s).g(cVarL.f3318i + 8).b(cVarL.f3319j + 8).a()).k0(cVarL.f3317h).b0(arrayList).g0(cVarL.f3329t).K());
                this.f2475l = true;
                this.f2474k.g(cVarL);
                this.f2474k.f(bVarJ);
                this.f2467d.d();
                this.f2468e.d();
            }
        }
        if (this.f2469f.b(i6)) {
            w wVar7 = this.f2469f;
            this.f2478o.S(this.f2469f.f2613d, O0.d.r(wVar7.f2613d, wVar7.f2614e));
            this.f2478o.U(4);
            this.f2464a.a(j6, this.f2478o);
        }
        if (this.f2474k.c(j5, i5, this.f2475l)) {
            this.f2477n = false;
        }
    }

    @RequiresNonNull({"sampleReader"})
    private void h(byte[] bArr, int i5, int i6) {
        if (!this.f2475l || this.f2474k.d()) {
            this.f2467d.a(bArr, i5, i6);
            this.f2468e.a(bArr, i5, i6);
        }
        this.f2469f.a(bArr, i5, i6);
        this.f2474k.a(bArr, i5, i6);
    }

    @RequiresNonNull({"sampleReader"})
    private void i(long j5, int i5, long j6) {
        if (!this.f2475l || this.f2474k.d()) {
            this.f2467d.e(i5);
            this.f2468e.e(i5);
        }
        this.f2469f.e(i5);
        this.f2474k.j(j5, i5, j6, this.f2477n);
    }

    @Override // K1.InterfaceC0418m
    public void b() {
        this.f2470g = 0L;
        this.f2477n = false;
        this.f2476m = -9223372036854775807L;
        O0.d.a(this.f2471h);
        this.f2467d.d();
        this.f2468e.d();
        this.f2469f.d();
        b bVar = this.f2474k;
        if (bVar != null) {
            bVar.h();
        }
    }

    @Override // K1.InterfaceC0418m
    public void c(N0.v vVar) {
        a();
        int iF = vVar.f();
        int iG = vVar.g();
        byte[] bArrE = vVar.e();
        this.f2470g += (long) vVar.a();
        this.f2473j.e(vVar, vVar.a());
        while (true) {
            int iC = O0.d.c(bArrE, iF, iG, this.f2471h);
            if (iC == iG) {
                this.h(bArrE, iF, iG);
                return;
            }
            int iF2 = O0.d.f(bArrE, iC);
            int i5 = iC - iF;
            if (i5 > 0) {
                this.h(bArrE, iF, iC);
            }
            int i6 = iG - iC;
            long j5 = this.f2470g - ((long) i6);
            p pVar = this;
            pVar.g(j5, i6, i5 < 0 ? -i5 : 0, this.f2476m);
            pVar.i(j5, iF2, pVar.f2476m);
            iF = iC + 3;
            this = pVar;
        }
    }

    @Override // K1.InterfaceC0418m
    public void d(p023e1.r rVar, K.d dVar) {
        dVar.a();
        this.f2472i = dVar.b();
        O oS = rVar.s(dVar.c(), 2);
        this.f2473j = oS;
        this.f2474k = new b(oS, this.f2465b, this.f2466c);
        this.f2464a.b(rVar, dVar);
    }

    @Override // K1.InterfaceC0418m
    public void e(boolean z4) {
        a();
        if (z4) {
            this.f2474k.b(this.f2470g);
        }
    }

    @Override // K1.InterfaceC0418m
    public void f(long j5, int i5) {
        this.f2476m = j5;
        this.f2477n |= (i5 & 2) != 0;
    }
}
