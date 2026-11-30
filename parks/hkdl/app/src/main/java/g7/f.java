package g7;

import com.google.common.collect.b2;
import com.google.common.collect.j0;
import z5.e0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class f implements a {
    public final j0<a> a;
    private final int b;

    private f(int i, j0<a> j0Var) {
        this.b = i;
        this.a = j0Var;
    }

    private static a a(int i, int i2, e0 e0Var) {
        switch (i) {
            case 1718776947:
                return g.d(i2, e0Var);
            case 1751742049:
                return c.b(e0Var);
            case 1752331379:
                return d.c(e0Var);
            case 1852994675:
                return h.a(e0Var);
            default:
                return null;
        }
    }

    public static f c(int i, e0 e0Var) {
        j0.a aVar = new j0.a();
        int iJ = e0Var.j();
        int iB = -2;
        while (e0Var.a() > 8) {
            int iD = e0Var.D();
            int iG = e0Var.g() + e0Var.D();
            e0Var.e0(iG);
            a aVarC = iD == 1414744396 ? c(e0Var.D(), e0Var) : a(iD, iB, e0Var);
            if (aVarC != null) {
                if (aVarC.getType() == 1752331379) {
                    iB = ((d) aVarC).b();
                }
                aVar.i(aVarC);
            }
            e0Var.f0(iG);
            e0Var.e0(iJ);
        }
        return new f(i, aVar.m());
    }

    public <T extends a> T b(Class<T> cls) {
        b2 b2VarH = this.a.h();
        while (b2VarH.hasNext()) {
            T t = (T) b2VarH.next();
            if (t.getClass() == cls) {
                return t;
            }
        }
        return null;
    }

    @Override // g7.a
    public int getType() {
        return this.b;
    }
}
