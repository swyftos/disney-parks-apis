package p068f1;

import M0.C1466a;
import M0.G;
import java.io.IOException;
import java.util.Arrays;
import p042d1.InterfaceC3282q;
import p042d1.J;
import p042d1.K;
import p042d1.O;

/* JADX INFO: compiled from: ChunkReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final O f33256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f33257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f33258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f33259d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f33260e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f33261f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f33262g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f33263h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f33264i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f33265j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long[] f33266k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int[] f33267l;

    public e(int i10, int i11, long j10, int i12, O o10) {
        boolean z10 = true;
        if (i11 != 1 && i11 != 2) {
            z10 = false;
        }
        C1466a.a(z10);
        this.f33259d = j10;
        this.f33260e = i12;
        this.f33256a = o10;
        this.f33257b = d(i10, i11 == 2 ? 1667497984 : 1651965952);
        this.f33258c = i11 == 2 ? d(i10, 1650720768) : -1;
        this.f33266k = new long[512];
        this.f33267l = new int[512];
    }

    private static int d(int i10, int i11) {
        return (((i10 % 10) + 48) << 8) | ((i10 / 10) + 48) | i11;
    }

    private long e(int i10) {
        return (this.f33259d * ((long) i10)) / ((long) this.f33260e);
    }

    private K h(int i10) {
        return new K(((long) this.f33267l[i10]) * g(), this.f33266k[i10]);
    }

    public void a() {
        this.f33263h++;
    }

    public void b(long j10) {
        if (this.f33265j == this.f33267l.length) {
            long[] jArr = this.f33266k;
            this.f33266k = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
            int[] iArr = this.f33267l;
            this.f33267l = Arrays.copyOf(iArr, (iArr.length * 3) / 2);
        }
        long[] jArr2 = this.f33266k;
        int i10 = this.f33265j;
        jArr2[i10] = j10;
        this.f33267l[i10] = this.f33264i;
        this.f33265j = i10 + 1;
    }

    public void c() {
        this.f33266k = Arrays.copyOf(this.f33266k, this.f33265j);
        this.f33267l = Arrays.copyOf(this.f33267l, this.f33265j);
    }

    public long f() {
        return e(this.f33263h);
    }

    public long g() {
        return e(1);
    }

    public J.a i(long j10) {
        int iG = (int) (j10 / g());
        int iF = G.f(this.f33267l, iG, true, true);
        if (this.f33267l[iF] == iG) {
            return new J.a(h(iF));
        }
        K kH = h(iF);
        int i10 = iF + 1;
        return i10 < this.f33266k.length ? new J.a(kH, h(i10)) : new J.a(kH);
    }

    public boolean j(int i10) {
        return this.f33257b == i10 || this.f33258c == i10;
    }

    public void k() {
        this.f33264i++;
    }

    public boolean l() {
        return Arrays.binarySearch(this.f33267l, this.f33263h) >= 0;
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
    public boolean m(InterfaceC3282q interfaceC3282q) throws IOException {
        int i10 = this.f33262g;
        int iE = i10 - this.f33256a.e(interfaceC3282q, i10, false);
        this.f33262g = iE;
        boolean z10 = iE == 0;
        if (z10) {
            if (this.f33261f > 0) {
                this.f33256a.c(f(), l() ? 1 : 0, this.f33261f, 0, null);
            }
            a();
        }
        return z10;
    }

    public void n(int i10) {
        this.f33261f = i10;
        this.f33262g = i10;
    }

    public void o(long j10) {
        if (this.f33265j == 0) {
            this.f33263h = 0;
        } else {
            this.f33263h = this.f33267l[G.g(this.f33266k, j10, true, true)];
        }
    }
}
