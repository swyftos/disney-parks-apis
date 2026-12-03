package R0;

import K0.E;
import N0.C0574a;
import android.util.Pair;

/* JADX INFO: compiled from: AbstractConcatenatedTimeline.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class a extends E {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f3781e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Y0.r f3782f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f3783g;

    public a(boolean z4, Y0.r rVar) {
        this.f3783g = z4;
        this.f3782f = rVar;
        this.f3781e = rVar.b();
    }

    private int B(int i5, boolean z4) {
        if (z4) {
            return this.f3782f.e(i5);
        }
        if (i5 < this.f3781e - 1) {
            return i5 + 1;
        }
        return -1;
    }

    private int C(int i5, boolean z4) {
        if (z4) {
            return this.f3782f.d(i5);
        }
        if (i5 > 0) {
            return i5 - 1;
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

    protected abstract int A(int i5);

    protected abstract E D(int i5);

    @Override // K0.E
    public int a(boolean z4) {
        if (this.f3781e == 0) {
            return -1;
        }
        if (this.f3783g) {
            z4 = false;
        }
        int iH = z4 ? this.f3782f.h() : 0;
        while (D(iH).q()) {
            iH = B(iH, z4);
            if (iH == -1) {
                return -1;
            }
        }
        return A(iH) + D(iH).a(z4);
    }

    @Override // K0.E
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

    @Override // K0.E
    public int c(boolean z4) {
        int i5 = this.f3781e;
        if (i5 == 0) {
            return -1;
        }
        if (this.f3783g) {
            z4 = false;
        }
        int iF = z4 ? this.f3782f.f() : i5 - 1;
        while (D(iF).q()) {
            iF = C(iF, z4);
            if (iF == -1) {
                return -1;
            }
        }
        return A(iF) + D(iF).c(z4);
    }

    @Override // K0.E
    public int e(int i5, int i6, boolean z4) {
        if (this.f3783g) {
            if (i6 == 1) {
                i6 = 2;
            }
            z4 = false;
        }
        int iU = u(i5);
        int iA = A(iU);
        int iE = D(iU).e(i5 - iA, i6 != 2 ? i6 : 0, z4);
        if (iE != -1) {
            return iA + iE;
        }
        int iB = B(iU, z4);
        while (iB != -1 && D(iB).q()) {
            iB = B(iB, z4);
        }
        if (iB != -1) {
            return A(iB) + D(iB).a(z4);
        }
        if (i6 == 2) {
            return a(z4);
        }
        return -1;
    }

    @Override // K0.E
    public final E.b g(int i5, E.b bVar, boolean z4) {
        int iT = t(i5);
        int iA = A(iT);
        D(iT).g(i5 - z(iT), bVar, z4);
        bVar.f1572c += iA;
        if (z4) {
            bVar.f1571b = y(x(iT), C0574a.e(bVar.f1571b));
        }
        return bVar;
    }

    @Override // K0.E
    public final E.b h(Object obj, E.b bVar) {
        Object objW = w(obj);
        Object objV = v(obj);
        int iS = s(objW);
        int iA = A(iS);
        D(iS).h(objV, bVar);
        bVar.f1572c += iA;
        bVar.f1571b = obj;
        return bVar;
    }

    @Override // K0.E
    public int l(int i5, int i6, boolean z4) {
        if (this.f3783g) {
            if (i6 == 1) {
                i6 = 2;
            }
            z4 = false;
        }
        int iU = u(i5);
        int iA = A(iU);
        int iL = D(iU).l(i5 - iA, i6 != 2 ? i6 : 0, z4);
        if (iL != -1) {
            return iA + iL;
        }
        int iC = C(iU, z4);
        while (iC != -1 && D(iC).q()) {
            iC = C(iC, z4);
        }
        if (iC != -1) {
            return A(iC) + D(iC).c(z4);
        }
        if (i6 == 2) {
            return c(z4);
        }
        return -1;
    }

    @Override // K0.E
    public final Object m(int i5) {
        int iT = t(i5);
        return y(x(iT), D(iT).m(i5 - z(iT)));
    }

    @Override // K0.E
    public final E.c o(int i5, E.c cVar, long j5) {
        int iU = u(i5);
        int iA = A(iU);
        int iZ = z(iU);
        D(iU).o(i5 - iA, cVar, j5);
        Object objX = x(iU);
        if (!E.c.f1583q.equals(cVar.f1593a)) {
            objX = y(objX, cVar.f1593a);
        }
        cVar.f1593a = objX;
        cVar.f1606n += iZ;
        cVar.f1607o += iZ;
        return cVar;
    }

    protected abstract int s(Object obj);

    protected abstract int t(int i5);

    protected abstract int u(int i5);

    protected abstract Object x(int i5);

    protected abstract int z(int i5);
}
