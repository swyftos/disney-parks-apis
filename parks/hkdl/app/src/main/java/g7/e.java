package g7;

import com.google.common.base.p;
import e7.n0;
import e7.o0;
import e7.r;
import e7.u0;
import java.io.IOException;
import java.util.Arrays;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class e {
    private final d a;
    private final u0 b;
    private final int c;
    private final int d;
    private final long e;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private long l;
    private long[] m;
    private int[] n;

    public e(int i, d dVar, u0 u0Var) {
        this.a = dVar;
        int iB = dVar.b();
        boolean z = true;
        if (iB != 1 && iB != 2) {
            z = false;
        }
        p.d(z);
        this.c = d(i, iB == 2 ? 1667497984 : 1651965952);
        this.e = dVar.a();
        this.b = u0Var;
        this.d = iB == 2 ? d(i, 1650720768) : -1;
        this.l = -1L;
        this.m = new long[512];
        this.n = new int[512];
        this.f = dVar.e;
    }

    private static int d(int i, int i2) {
        return (((i % 10) + 48) << 8) | ((i / 10) + 48) | i2;
    }

    private long e(int i) {
        return (this.e * ((long) i)) / ((long) this.f);
    }

    private o0 h(int i) {
        return new o0(((long) this.n[i]) * g(), this.m[i]);
    }

    public void a() {
        this.i++;
    }

    public void b(long j, boolean z) {
        if (this.l == -1) {
            this.l = j;
        }
        if (z) {
            if (this.k == this.n.length) {
                long[] jArr = this.m;
                this.m = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                int[] iArr = this.n;
                this.n = Arrays.copyOf(iArr, (iArr.length * 3) / 2);
            }
            long[] jArr2 = this.m;
            int i = this.k;
            jArr2[i] = j;
            this.n[i] = this.j;
            this.k = i + 1;
        }
        this.j++;
    }

    public void c() {
        int i;
        this.m = Arrays.copyOf(this.m, this.k);
        this.n = Arrays.copyOf(this.n, this.k);
        if (!k() || this.a.g == 0 || (i = this.k) <= 0) {
            return;
        }
        this.f = i;
    }

    public long f() {
        return e(this.i);
    }

    public long g() {
        return e(1);
    }

    public n0.a i(long j) {
        if (this.k == 0) {
            return new n0.a(new o0(0L, this.l));
        }
        int iG = (int) (j / g());
        int iG2 = t0.g(this.n, iG, true, true);
        if (this.n[iG2] == iG) {
            return new n0.a(h(iG2));
        }
        o0 o0VarH = h(iG2);
        int i = iG2 + 1;
        return i < this.m.length ? new n0.a(o0VarH, h(i)) : new n0.a(o0VarH);
    }

    public boolean j(int i) {
        return this.c == i || this.d == i;
    }

    public boolean k() {
        return (this.c & 1651965952) == 1651965952;
    }

    public boolean l() {
        return Arrays.binarySearch(this.n, this.i) >= 0;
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
    public boolean m(r rVar) throws IOException {
        int i = this.h;
        int iD = i - this.b.d(rVar, i, false);
        this.h = iD;
        boolean z = iD == 0;
        if (z) {
            if (this.g > 0) {
                this.b.b(f(), l() ? 1 : 0, this.g, 0, null);
            }
            a();
        }
        return z;
    }

    public void n(int i) {
        this.g = i;
        this.h = i;
    }

    public void o(long j) {
        if (this.k == 0) {
            this.i = 0;
        } else {
            this.i = this.n[t0.h(this.m, j, true, true)];
        }
    }
}
