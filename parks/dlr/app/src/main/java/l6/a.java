package l6;

import android.util.Pair;
import b7.d1;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public abstract class a extends e6.d0 {
    private final int e;
    private final d1 f;
    private final boolean g;

    public a(boolean z, d1 d1Var) {
        this.g = z;
        this.f = d1Var;
        this.e = d1Var.getLength();
    }

    private int B(int i, boolean z) {
        if (z) {
            return this.f.getNextIndex(i);
        }
        if (i < this.e - 1) {
            return i + 1;
        }
        return -1;
    }

    private int C(int i, boolean z) {
        if (z) {
            return this.f.getPreviousIndex(i);
        }
        if (i > 0) {
            return i - 1;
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

    protected abstract int A(int i);

    protected abstract e6.d0 D(int i);

    @Override // e6.d0
    public int a(boolean z) {
        if (this.e == 0) {
            return -1;
        }
        if (this.g) {
            z = false;
        }
        int firstIndex = z ? this.f.getFirstIndex() : 0;
        while (D(firstIndex).q()) {
            firstIndex = B(firstIndex, z);
            if (firstIndex == -1) {
                return -1;
            }
        }
        return A(firstIndex) + D(firstIndex).a(z);
    }

    @Override // e6.d0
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

    @Override // e6.d0
    public int c(boolean z) {
        int i = this.e;
        if (i == 0) {
            return -1;
        }
        if (this.g) {
            z = false;
        }
        int lastIndex = z ? this.f.getLastIndex() : i - 1;
        while (D(lastIndex).q()) {
            lastIndex = C(lastIndex, z);
            if (lastIndex == -1) {
                return -1;
            }
        }
        return A(lastIndex) + D(lastIndex).c(z);
    }

    @Override // e6.d0
    public int e(int i, int i2, boolean z) {
        if (this.g) {
            if (i2 == 1) {
                i2 = 2;
            }
            z = false;
        }
        int iU = u(i);
        int iA = A(iU);
        int iE = D(iU).e(i - iA, i2 != 2 ? i2 : 0, z);
        if (iE != -1) {
            return iA + iE;
        }
        int iB = B(iU, z);
        while (iB != -1 && D(iB).q()) {
            iB = B(iB, z);
        }
        if (iB != -1) {
            return A(iB) + D(iB).a(z);
        }
        if (i2 == 2) {
            return a(z);
        }
        return -1;
    }

    @Override // e6.d0
    public final e6.d0.b g(int i, e6.d0.b bVar, boolean z) {
        int iT = t(i);
        int iA = A(iT);
        D(iT).g(i - z(iT), bVar, z);
        bVar.c += iA;
        if (z) {
            bVar.b = y(x(iT), com.google.common.base.s.s(bVar.b));
        }
        return bVar;
    }

    @Override // e6.d0
    public final e6.d0.b h(Object obj, e6.d0.b bVar) {
        Object objW = w(obj);
        Object objV = v(obj);
        int iS = s(objW);
        int iA = A(iS);
        D(iS).h(objV, bVar);
        bVar.c += iA;
        bVar.b = obj;
        return bVar;
    }

    @Override // e6.d0
    public int l(int i, int i2, boolean z) {
        if (this.g) {
            if (i2 == 1) {
                i2 = 2;
            }
            z = false;
        }
        int iU = u(i);
        int iA = A(iU);
        int iL = D(iU).l(i - iA, i2 != 2 ? i2 : 0, z);
        if (iL != -1) {
            return iA + iL;
        }
        int iC = C(iU, z);
        while (iC != -1 && D(iC).q()) {
            iC = C(iC, z);
        }
        if (iC != -1) {
            return A(iC) + D(iC).c(z);
        }
        if (i2 == 2) {
            return c(z);
        }
        return -1;
    }

    @Override // e6.d0
    public final Object m(int i) {
        int iT = t(i);
        return y(x(iT), D(iT).m(i - z(iT)));
    }

    @Override // e6.d0
    public final e6.d0.c o(int i, e6.d0.c cVar, long j) {
        int iU = u(i);
        int iA = A(iU);
        int iZ = z(iU);
        D(iU).o(i - iA, cVar, j);
        Object objX = x(iU);
        if (!e6.d0.c.q.equals(cVar.a)) {
            objX = y(objX, cVar.a);
        }
        cVar.a = objX;
        cVar.n += iZ;
        cVar.o += iZ;
        return cVar;
    }

    protected abstract int s(Object obj);

    protected abstract int t(int i);

    protected abstract int u(int i);

    protected abstract Object x(int i);

    protected abstract int z(int i);
}
