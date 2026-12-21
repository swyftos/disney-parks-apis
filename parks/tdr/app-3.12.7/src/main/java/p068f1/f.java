package p068f1;

import M0.v;
import p267u5.AbstractC5173t;
import p267u5.Y;

/* JADX INFO: compiled from: ListChunk.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class f implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC5173t<a> f33268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f33269b;

    private f(int i10, AbstractC5173t<a> abstractC5173t) {
        this.f33269b = i10;
        this.f33268a = abstractC5173t;
    }

    private static a a(int i10, int i11, v vVar) {
        switch (i10) {
            case 1718776947:
                return g.d(i11, vVar);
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

    public static f c(int i10, v vVar) {
        AbstractC5173t.a aVar = new AbstractC5173t.a();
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
                aVar.a(aVarC);
            }
            vVar.U(iF);
            vVar.T(iG);
        }
        return new f(i10, aVar.k());
    }

    public <T extends a> T b(Class<T> cls) {
        Y<a> it = this.f33268a.iterator();
        while (it.hasNext()) {
            T t10 = (T) it.next();
            if (t10.getClass() == cls) {
                return t10;
            }
        }
        return null;
    }

    @Override // p068f1.a
    public int getType() {
        return this.f33269b;
    }
}
