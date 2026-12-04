package p033g1;

import N0.C0574a;
import N0.G;
import java.io.IOException;
import java.util.Arrays;
import p023e1.InterfaceC1162q;
import p023e1.J;
import p023e1.K;
import p023e1.O;

/* JADX INFO: compiled from: ChunkReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final O f17374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f17375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f17376c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f17377d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f17378e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f17379f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f17380g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f17381h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f17382i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f17383j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long[] f17384k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int[] f17385l;

    public e(int i5, int i6, long j5, int i7, O o5) {
        boolean z4 = true;
        if (i6 != 1 && i6 != 2) {
            z4 = false;
        }
        C0574a.a(z4);
        this.f17377d = j5;
        this.f17378e = i7;
        this.f17374a = o5;
        this.f17375b = d(i5, i6 == 2 ? 1667497984 : 1651965952);
        this.f17376c = i6 == 2 ? d(i5, 1650720768) : -1;
        this.f17384k = new long[512];
        this.f17385l = new int[512];
    }

    private static int d(int i5, int i6) {
        return (((i5 % 10) + 48) << 8) | ((i5 / 10) + 48) | i6;
    }

    private long e(int i5) {
        return (this.f17377d * ((long) i5)) / ((long) this.f17378e);
    }

    private K h(int i5) {
        return new K(((long) this.f17385l[i5]) * g(), this.f17384k[i5]);
    }

    public void a() {
        this.f17381h++;
    }

    public void b(long j5) {
        if (this.f17383j == this.f17385l.length) {
            long[] jArr = this.f17384k;
            this.f17384k = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
            int[] iArr = this.f17385l;
            this.f17385l = Arrays.copyOf(iArr, (iArr.length * 3) / 2);
        }
        long[] jArr2 = this.f17384k;
        int i5 = this.f17383j;
        jArr2[i5] = j5;
        this.f17385l[i5] = this.f17382i;
        this.f17383j = i5 + 1;
    }

    public void c() {
        this.f17384k = Arrays.copyOf(this.f17384k, this.f17383j);
        this.f17385l = Arrays.copyOf(this.f17385l, this.f17383j);
    }

    public long f() {
        return e(this.f17381h);
    }

    public long g() {
        return e(1);
    }

    public J.a i(long j5) {
        int iG = (int) (j5 / g());
        int iF = G.f(this.f17385l, iG, true, true);
        if (this.f17385l[iF] == iG) {
            return new J.a(h(iF));
        }
        K kH = h(iF);
        int i5 = iF + 1;
        return i5 < this.f17384k.length ? new J.a(kH, h(i5)) : new J.a(kH);
    }

    public boolean j(int i5) {
        return this.f17375b == i5 || this.f17376c == i5;
    }

    public void k() {
        this.f17382i++;
    }

    public boolean l() {
        return Arrays.binarySearch(this.f17385l, this.f17381h) >= 0;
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
    public boolean m(InterfaceC1162q interfaceC1162q) throws IOException {
        int i5 = this.f17380g;
        int iF = i5 - this.f17374a.f(interfaceC1162q, i5, false);
        this.f17380g = iF;
        boolean z4 = iF == 0;
        if (z4) {
            if (this.f17379f > 0) {
                this.f17374a.b(f(), l() ? 1 : 0, this.f17379f, 0, null);
            }
            a();
        }
        return z4;
    }

    public void n(int i5) {
        this.f17379f = i5;
        this.f17380g = i5;
    }

    public void o(long j5) {
        if (this.f17383j == 0) {
            this.f17381h = 0;
        } else {
            this.f17381h = this.f17385l[G.g(this.f17384k, j5, true, true)];
        }
    }
}
