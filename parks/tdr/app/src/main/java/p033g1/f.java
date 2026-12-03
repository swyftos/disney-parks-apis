package p033g1;

import N0.v;
import v5.Y;
import v5.t;

/* JADX INFO: compiled from: ListChunk.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class f implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t<a> f17386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f17387b;

    private f(int i5, t<a> tVar) {
        this.f17387b = i5;
        this.f17386a = tVar;
    }

    private static a a(int i5, int i6, v vVar) {
        switch (i5) {
            case 1718776947:
                return g.d(i6, vVar);
            case 1751742049:
                return c.b(vVar);
            case 1752331379:
                return d.c(vVar);
            case 1852994675:
                return h.a(vVar);
            default:
                return null;
        }
    }

    public static f c(int i5, v vVar) {
        t.a aVar = new t.a();
        int iG = vVar.g();
        int iB = -2;
        while (vVar.a() > 8) {
            int iU = vVar.u();
            int iF = vVar.f() + vVar.u();
            vVar.T(iF);
            a aVarC = iU == 1414744396 ? c(vVar.u(), vVar) : a(iU, iB, vVar);
            if (aVarC != null) {
                if (aVarC.getType() == 1752331379) {
                    iB = ((d) aVarC).b();
                }
                aVar.h(aVarC);
            }
            vVar.U(iF);
            vVar.T(iG);
        }
        return new f(i5, aVar.k());
    }

    public <T extends a> T b(Class<T> cls) {
        Y yK = this.f17386a.k();
        while (yK.hasNext()) {
            T t5 = (T) yK.next();
            if (t5.getClass() == cls) {
                return t5;
            }
        }
        return null;
    }

    @Override // p033g1.a
    public int getType() {
        return this.f17387b;
    }
}
