package J1;

import J0.C0889h;
import M0.C1466a;
import M0.C1469d;
import java.util.Collections;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p042d1.O;

/* JADX INFO: compiled from: H265Reader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class q implements InterfaceC0906m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final F f4069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f4070b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private O f4071c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f4072d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f4073e;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f4080l;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean[] f4074f = new boolean[3];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final w f4075g = new w(32, 128);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final w f4076h = new w(33, 128);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final w f4077i = new w(34, 128);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final w f4078j = new w(39, 128);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final w f4079k = new w(40, 128);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f4081m = -9223372036854775807L;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final M0.v f4082n = new M0.v();

    /* JADX INFO: compiled from: H265Reader.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final O f4083a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f4084b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f4085c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f4086d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f4087e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f4088f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f4089g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f4090h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f4091i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f4092j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f4093k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f4094l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f4095m;

        public a(O o10) {
            this.f4083a = o10;
        }

        private static boolean c(int i10) {
            return (32 <= i10 && i10 <= 35) || i10 == 39;
        }

        private static boolean d(int i10) {
            return i10 < 32 || i10 == 40;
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
            long j10 = this.f4094l;
            if (j10 == -9223372036854775807L) {
                return;
            }
            boolean z10 = this.f4095m;
            this.f4083a.c(j10, z10 ? 1 : 0, (int) (this.f4084b - this.f4093k), i10, null);
        }

        public void a(long j10) {
            this.f4095m = this.f4085c;
            e((int) (j10 - this.f4084b));
            this.f4093k = this.f4084b;
            this.f4084b = j10;
            e(0);
            this.f4091i = false;
        }

        public void b(long j10, int i10, boolean z10) {
            if (this.f4092j && this.f4089g) {
                this.f4095m = this.f4085c;
                this.f4092j = false;
            } else if (this.f4090h || this.f4089g) {
                if (z10 && this.f4091i) {
                    e(i10 + ((int) (j10 - this.f4084b)));
                }
                this.f4093k = this.f4084b;
                this.f4094l = this.f4087e;
                this.f4095m = this.f4085c;
                this.f4091i = true;
            }
        }

        public void f(byte[] bArr, int i10, int i11) {
            if (this.f4088f) {
                int i12 = this.f4086d;
                int i13 = (i10 + 2) - i12;
                if (i13 >= i11) {
                    this.f4086d = i12 + (i11 - i10);
                } else {
                    this.f4089g = (bArr[i13] & 128) != 0;
                    this.f4088f = false;
                }
            }
        }

        public void g() {
            this.f4088f = false;
            this.f4089g = false;
            this.f4090h = false;
            this.f4091i = false;
            this.f4092j = false;
        }

        public void h(long j10, int i10, int i11, long j11, boolean z10) {
            this.f4089g = false;
            this.f4090h = false;
            this.f4087e = j11;
            this.f4086d = 0;
            this.f4084b = j10;
            if (!d(i11)) {
                if (this.f4091i && !this.f4092j) {
                    if (z10) {
                        e(i10);
                    }
                    this.f4091i = false;
                }
                if (c(i11)) {
                    this.f4090h = !this.f4092j;
                    this.f4092j = true;
                }
            }
            boolean z11 = i11 >= 16 && i11 <= 21;
            this.f4085c = z11;
            this.f4088f = z11 || i11 <= 9;
        }
    }

    public q(F f10) {
        this.f4069a = f10;
    }

    @EnsuresNonNull({"output", "sampleReader"})
    private void b() {
        C1466a.i(this.f4071c);
        M0.G.h(this.f4072d);
    }

    @RequiresNonNull({"output", "sampleReader"})
    private void g(long j10, int i10, int i11, long j11) {
        this.f4072d.b(j10, i10, this.f4073e);
        if (!this.f4073e) {
            this.f4075g.b(i11);
            this.f4076h.b(i11);
            this.f4077i.b(i11);
            if (this.f4075g.c() && this.f4076h.c() && this.f4077i.c()) {
                this.f4071c.f(i(this.f4070b, this.f4075g, this.f4076h, this.f4077i));
                this.f4073e = true;
            }
        }
        if (this.f4078j.b(i11)) {
            w wVar = this.f4078j;
            this.f4082n.S(this.f4078j.f4168d, N0.d.r(wVar.f4168d, wVar.f4169e));
            this.f4082n.V(5);
            this.f4069a.a(j11, this.f4082n);
        }
        if (this.f4079k.b(i11)) {
            w wVar2 = this.f4079k;
            this.f4082n.S(this.f4079k.f4168d, N0.d.r(wVar2.f4168d, wVar2.f4169e));
            this.f4082n.V(5);
            this.f4069a.a(j11, this.f4082n);
        }
    }

    @RequiresNonNull({"sampleReader"})
    private void h(byte[] bArr, int i10, int i11) {
        this.f4072d.f(bArr, i10, i11);
        if (!this.f4073e) {
            this.f4075g.a(bArr, i10, i11);
            this.f4076h.a(bArr, i10, i11);
            this.f4077i.a(bArr, i10, i11);
        }
        this.f4078j.a(bArr, i10, i11);
        this.f4079k.a(bArr, i10, i11);
    }

    private static J0.r i(String str, w wVar, w wVar2, w wVar3) {
        int i10 = wVar.f4169e;
        byte[] bArr = new byte[wVar2.f4169e + i10 + wVar3.f4169e];
        System.arraycopy(wVar.f4168d, 0, bArr, 0, i10);
        System.arraycopy(wVar2.f4168d, 0, bArr, wVar.f4169e, wVar2.f4169e);
        System.arraycopy(wVar3.f4168d, 0, bArr, wVar.f4169e + wVar2.f4169e, wVar3.f4169e);
        N0.d.a aVarH = N0.d.h(wVar2.f4168d, 3, wVar2.f4169e);
        return new J0.r.b().a0(str).o0("video/hevc").O(C1469d.c(aVarH.f8928a, aVarH.f8929b, aVarH.f8930c, aVarH.f8931d, aVarH.f8935h, aVarH.f8936i)).t0(aVarH.f8938k).Y(aVarH.f8939l).P(new C0889h.b().d(aVarH.f8942o).c(aVarH.f8943p).e(aVarH.f8944q).g(aVarH.f8933f + 8).b(aVarH.f8934g + 8).a()).k0(aVarH.f8940m).g0(aVarH.f8941n).b0(Collections.singletonList(bArr)).K();
    }

    @RequiresNonNull({"sampleReader"})
    private void j(long j10, int i10, int i11, long j11) {
        this.f4072d.h(j10, i10, i11, j11, this.f4073e);
        if (!this.f4073e) {
            this.f4075g.e(i11);
            this.f4076h.e(i11);
            this.f4077i.e(i11);
        }
        this.f4078j.e(i11);
        this.f4079k.e(i11);
    }

    @Override // J1.InterfaceC0906m
    public void a(M0.v vVar) {
        b();
        while (vVar.a() > 0) {
            int iF = vVar.f();
            int iG = vVar.g();
            byte[] bArrE = vVar.e();
            this.f4080l += (long) vVar.a();
            this.f4071c.d(vVar, vVar.a());
            while (iF < iG) {
                int iC = N0.d.c(bArrE, iF, iG, this.f4074f);
                if (iC == iG) {
                    h(bArrE, iF, iG);
                    return;
                }
                int iE = N0.d.e(bArrE, iC);
                int i10 = iC - iF;
                if (i10 > 0) {
                    h(bArrE, iF, iC);
                }
                int i11 = iG - iC;
                long j10 = this.f4080l - ((long) i11);
                g(j10, i11, i10 < 0 ? -i10 : 0, this.f4081m);
                j(j10, i11, iE, this.f4081m);
                iF = iC + 3;
            }
        }
    }

    @Override // J1.InterfaceC0906m
    public void c() {
        this.f4080l = 0L;
        this.f4081m = -9223372036854775807L;
        N0.d.a(this.f4074f);
        this.f4075g.d();
        this.f4076h.d();
        this.f4077i.d();
        this.f4078j.d();
        this.f4079k.d();
        a aVar = this.f4072d;
        if (aVar != null) {
            aVar.g();
        }
    }

    @Override // J1.InterfaceC0906m
    public void d(boolean z10) {
        b();
        if (z10) {
            this.f4072d.a(this.f4080l);
        }
    }

    @Override // J1.InterfaceC0906m
    public void e(p042d1.r rVar, K.d dVar) {
        dVar.a();
        this.f4070b = dVar.b();
        O oS = rVar.s(dVar.c(), 2);
        this.f4071c = oS;
        this.f4072d = new a(oS);
        this.f4069a.b(rVar, dVar);
    }

    @Override // J1.InterfaceC0906m
    public void f(long j10, int i10) {
        this.f4081m = j10;
    }
}
