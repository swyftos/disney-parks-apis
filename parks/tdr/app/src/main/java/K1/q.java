package K1;

import K0.C0401h;
import N0.C0574a;
import N0.C0577d;
import java.util.Collections;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p023e1.O;

/* JADX INFO: compiled from: H265Reader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class q implements InterfaceC0418m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final F f2514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private O f2516c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f2517d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f2518e;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f2525l;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean[] f2519f = new boolean[3];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final w f2520g = new w(32, 128);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final w f2521h = new w(33, 128);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final w f2522i = new w(34, 128);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final w f2523j = new w(39, 128);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final w f2524k = new w(40, 128);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f2526m = -9223372036854775807L;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final N0.v f2527n = new N0.v();

    /* JADX INFO: compiled from: H265Reader.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final O f2528a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f2529b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f2530c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f2531d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f2532e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f2533f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f2534g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f2535h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f2536i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f2537j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f2538k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f2539l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f2540m;

        public a(O o5) {
            this.f2528a = o5;
        }

        private static boolean c(int i5) {
            return (32 <= i5 && i5 <= 35) || i5 == 39;
        }

        private static boolean d(int i5) {
            return i5 < 32 || i5 == 40;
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
            long j5 = this.f2539l;
            if (j5 == -9223372036854775807L) {
                return;
            }
            boolean z4 = this.f2540m;
            this.f2528a.b(j5, z4 ? 1 : 0, (int) (this.f2529b - this.f2538k), i5, null);
        }

        public void a(long j5) {
            this.f2540m = this.f2530c;
            e((int) (j5 - this.f2529b));
            this.f2538k = this.f2529b;
            this.f2529b = j5;
            e(0);
            this.f2536i = false;
        }

        public void b(long j5, int i5, boolean z4) {
            if (this.f2537j && this.f2534g) {
                this.f2540m = this.f2530c;
                this.f2537j = false;
            } else if (this.f2535h || this.f2534g) {
                if (z4 && this.f2536i) {
                    e(i5 + ((int) (j5 - this.f2529b)));
                }
                this.f2538k = this.f2529b;
                this.f2539l = this.f2532e;
                this.f2540m = this.f2530c;
                this.f2536i = true;
            }
        }

        public void f(byte[] bArr, int i5, int i6) {
            if (this.f2533f) {
                int i7 = this.f2531d;
                int i8 = (i5 + 2) - i7;
                if (i8 >= i6) {
                    this.f2531d = i7 + (i6 - i5);
                } else {
                    this.f2534g = (bArr[i8] & 128) != 0;
                    this.f2533f = false;
                }
            }
        }

        public void g() {
            this.f2533f = false;
            this.f2534g = false;
            this.f2535h = false;
            this.f2536i = false;
            this.f2537j = false;
        }

        public void h(long j5, int i5, int i6, long j6, boolean z4) {
            this.f2534g = false;
            this.f2535h = false;
            this.f2532e = j6;
            this.f2531d = 0;
            this.f2529b = j5;
            if (!d(i6)) {
                if (this.f2536i && !this.f2537j) {
                    if (z4) {
                        e(i5);
                    }
                    this.f2536i = false;
                }
                if (c(i6)) {
                    this.f2535h = !this.f2537j;
                    this.f2537j = true;
                }
            }
            boolean z5 = i6 >= 16 && i6 <= 21;
            this.f2530c = z5;
            this.f2533f = z5 || i6 <= 9;
        }
    }

    public q(F f5) {
        this.f2514a = f5;
    }

    @EnsuresNonNull({"output", "sampleReader"})
    private void a() {
        C0574a.i(this.f2516c);
        N0.G.h(this.f2517d);
    }

    @RequiresNonNull({"output", "sampleReader"})
    private void g(long j5, int i5, int i6, long j6) {
        this.f2517d.b(j5, i5, this.f2518e);
        if (!this.f2518e) {
            this.f2520g.b(i6);
            this.f2521h.b(i6);
            this.f2522i.b(i6);
            if (this.f2520g.c() && this.f2521h.c() && this.f2522i.c()) {
                this.f2516c.a(i(this.f2515b, this.f2520g, this.f2521h, this.f2522i));
                this.f2518e = true;
            }
        }
        if (this.f2523j.b(i6)) {
            w wVar = this.f2523j;
            this.f2527n.S(this.f2523j.f2613d, O0.d.r(wVar.f2613d, wVar.f2614e));
            this.f2527n.V(5);
            this.f2514a.a(j6, this.f2527n);
        }
        if (this.f2524k.b(i6)) {
            w wVar2 = this.f2524k;
            this.f2527n.S(this.f2524k.f2613d, O0.d.r(wVar2.f2613d, wVar2.f2614e));
            this.f2527n.V(5);
            this.f2514a.a(j6, this.f2527n);
        }
    }

    @RequiresNonNull({"sampleReader"})
    private void h(byte[] bArr, int i5, int i6) {
        this.f2517d.f(bArr, i5, i6);
        if (!this.f2518e) {
            this.f2520g.a(bArr, i5, i6);
            this.f2521h.a(bArr, i5, i6);
            this.f2522i.a(bArr, i5, i6);
        }
        this.f2523j.a(bArr, i5, i6);
        this.f2524k.a(bArr, i5, i6);
    }

    private static K0.r i(String str, w wVar, w wVar2, w wVar3) {
        int i5 = wVar.f2614e;
        byte[] bArr = new byte[wVar2.f2614e + i5 + wVar3.f2614e];
        System.arraycopy(wVar.f2613d, 0, bArr, 0, i5);
        System.arraycopy(wVar2.f2613d, 0, bArr, wVar.f2614e, wVar2.f2614e);
        System.arraycopy(wVar3.f2613d, 0, bArr, wVar.f2614e + wVar2.f2614e, wVar3.f2614e);
        O0.d.a aVarH = O0.d.h(wVar2.f2613d, 3, wVar2.f2614e);
        return new K0.r.b().a0(str).o0("video/hevc").O(C0577d.c(aVarH.f3290a, aVarH.f3291b, aVarH.f3292c, aVarH.f3293d, aVarH.f3297h, aVarH.f3298i)).t0(aVarH.f3300k).Y(aVarH.f3301l).P(new C0401h.b().d(aVarH.f3304o).c(aVarH.f3305p).e(aVarH.f3306q).g(aVarH.f3295f + 8).b(aVarH.f3296g + 8).a()).k0(aVarH.f3302m).g0(aVarH.f3303n).b0(Collections.singletonList(bArr)).K();
    }

    @RequiresNonNull({"sampleReader"})
    private void j(long j5, int i5, int i6, long j6) {
        this.f2517d.h(j5, i5, i6, j6, this.f2518e);
        if (!this.f2518e) {
            this.f2520g.e(i6);
            this.f2521h.e(i6);
            this.f2522i.e(i6);
        }
        this.f2523j.e(i6);
        this.f2524k.e(i6);
    }

    @Override // K1.InterfaceC0418m
    public void b() {
        this.f2525l = 0L;
        this.f2526m = -9223372036854775807L;
        O0.d.a(this.f2519f);
        this.f2520g.d();
        this.f2521h.d();
        this.f2522i.d();
        this.f2523j.d();
        this.f2524k.d();
        a aVar = this.f2517d;
        if (aVar != null) {
            aVar.g();
        }
    }

    @Override // K1.InterfaceC0418m
    public void c(N0.v vVar) {
        a();
        while (vVar.a() > 0) {
            int iF = vVar.f();
            int iG = vVar.g();
            byte[] bArrE = vVar.e();
            this.f2525l += (long) vVar.a();
            this.f2516c.e(vVar, vVar.a());
            while (iF < iG) {
                int iC = O0.d.c(bArrE, iF, iG, this.f2519f);
                if (iC == iG) {
                    h(bArrE, iF, iG);
                    return;
                }
                int iE = O0.d.e(bArrE, iC);
                int i5 = iC - iF;
                if (i5 > 0) {
                    h(bArrE, iF, iC);
                }
                int i6 = iG - iC;
                long j5 = this.f2525l - ((long) i6);
                g(j5, i6, i5 < 0 ? -i5 : 0, this.f2526m);
                j(j5, i6, iE, this.f2526m);
                iF = iC + 3;
            }
        }
    }

    @Override // K1.InterfaceC0418m
    public void d(p023e1.r rVar, K.d dVar) {
        dVar.a();
        this.f2515b = dVar.b();
        O oS = rVar.s(dVar.c(), 2);
        this.f2516c = oS;
        this.f2517d = new a(oS);
        this.f2514a.b(rVar, dVar);
    }

    @Override // K1.InterfaceC0418m
    public void e(boolean z4) {
        a();
        if (z4) {
            this.f2517d.a(this.f2525l);
        }
    }

    @Override // K1.InterfaceC0418m
    public void f(long j5, int i5) {
        this.f2526m = j5;
    }
}
