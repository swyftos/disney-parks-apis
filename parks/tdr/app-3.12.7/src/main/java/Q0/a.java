package Q0;

import J0.E;
import M0.C1466a;
import android.util.Pair;

/* JADX INFO: compiled from: AbstractConcatenatedTimeline.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class a extends E {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f9994e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final X0.r f9995f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f9996g;

    public a(boolean z10, X0.r rVar) {
        this.f9996g = z10;
        this.f9995f = rVar;
        this.f9994e = rVar.b();
    }

    private int B(int i10, boolean z10) {
        if (z10) {
            return this.f9995f.e(i10);
        }
        if (i10 < this.f9994e - 1) {
            return i10 + 1;
        }
        return -1;
    }

    private int C(int i10, boolean z10) {
        if (z10) {
            return this.f9995f.d(i10);
        }
        if (i10 > 0) {
            return i10 - 1;
        }
        return -1;
    }

    public static Object v(Object obj) {
        return ((Pair) obj).second;
    }

    public static Object w(Object obj) {
        return ((Pair) obj).first;
    }

    public static Object y(Object obj, Object obj2) {
        return Pair.create(obj, obj2);
    }

    protected abstract int A(int i10);

    protected abstract E D(int i10);

    @Override // J0.E
    public int a(boolean z10) {
        if (this.f9994e == 0) {
            return -1;
        }
        if (this.f9996g) {
            z10 = false;
        }
        int iH = z10 ? this.f9995f.h() : 0;
        while (D(iH).q()) {
            iH = B(iH, z10);
            if (iH == -1) {
                return -1;
            }
        }
        return A(iH) + D(iH).a(z10);
    }

    @Override // J0.E
    public final int b(Object obj) {
        int iB;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Object objW = w(obj);
        Object objV = v(obj);
        int iS = s(objW);
        if (iS == -1 || (iB = D(iS).b(objV)) == -1) {
            return -1;
        }
        return z(iS) + iB;
    }

    @Override // J0.E
    public int c(boolean z10) {
        int i10 = this.f9994e;
        if (i10 == 0) {
            return -1;
        }
        if (this.f9996g) {
            z10 = false;
        }
        int iF = z10 ? this.f9995f.f() : i10 - 1;
        while (D(iF).q()) {
            iF = C(iF, z10);
            if (iF == -1) {
                return -1;
            }
        }
        return A(iF) + D(iF).c(z10);
    }

    @Override // J0.E
    public int e(int i10, int i11, boolean z10) {
        if (this.f9996g) {
            if (i11 == 1) {
                i11 = 2;
            }
            z10 = false;
        }
        int iU = u(i10);
        int iA = A(iU);
        int iE = D(iU).e(i10 - iA, i11 != 2 ? i11 : 0, z10);
        if (iE != -1) {
            return iA + iE;
        }
        int iB = B(iU, z10);
        while (iB != -1 && D(iB).q()) {
            iB = B(iB, z10);
        }
        if (iB != -1) {
            return A(iB) + D(iB).a(z10);
        }
        if (i11 == 2) {
            return a(z10);
        }
        return -1;
    }

    @Override // J0.E
    public final E.b g(int i10, E.b bVar, boolean z10) {
        int iT = t(i10);
        int iA = A(iT);
        D(iT).g(i10 - z(iT), bVar, z10);
        bVar.f3127c += iA;
        if (z10) {
            bVar.f3126b = y(x(iT), C1466a.e(bVar.f3126b));
        }
        return bVar;
    }

    @Override // J0.E
    public final E.b h(Object obj, E.b bVar) {
        Object objW = w(obj);
        Object objV = v(obj);
        int iS = s(objW);
        int iA = A(iS);
        D(iS).h(objV, bVar);
        bVar.f3127c += iA;
        bVar.f3126b = obj;
        return bVar;
    }

    @Override // J0.E
    public int l(int i10, int i11, boolean z10) {
        if (this.f9996g) {
            if (i11 == 1) {
                i11 = 2;
            }
            z10 = false;
        }
        int iU = u(i10);
        int iA = A(iU);
        int iL = D(iU).l(i10 - iA, i11 != 2 ? i11 : 0, z10);
        if (iL != -1) {
            return iA + iL;
        }
        int iC = C(iU, z10);
        while (iC != -1 && D(iC).q()) {
            iC = C(iC, z10);
        }
        if (iC != -1) {
            return A(iC) + D(iC).c(z10);
        }
        if (i11 == 2) {
            return c(z10);
        }
        return -1;
    }

    @Override // J0.E
    public final Object m(int i10) {
        int iT = t(i10);
        return y(x(iT), D(iT).m(i10 - z(iT)));
    }

    @Override // J0.E
    public final E.c o(int i10, E.c cVar, long j10) {
        int iU = u(i10);
        int iA = A(iU);
        int iZ = z(iU);
        D(iU).o(i10 - iA, cVar, j10);
        Object objX = x(iU);
        if (!E.c.f3138q.equals(cVar.f3148a)) {
            objX = y(objX, cVar.f3148a);
        }
        cVar.f3148a = objX;
        cVar.f3161n += iZ;
        cVar.f3162o += iZ;
        return cVar;
    }

    protected abstract int s(Object obj);

    protected abstract int t(int i10);

    protected abstract int u(int i10);

    protected abstract Object x(int i10);

    protected abstract int z(int i10);
}
