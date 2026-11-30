package l7;

import com.google.common.collect.i3;
import com.google.common.collect.y0;
import h6.c0;

/* JADX INFO: loaded from: classes13.dex */
final class f implements a {
    public final y0<a> a;
    private final int b;

    private f(int i, y0<a> y0Var) {
        this.b = i;
        this.a = y0Var;
    }

    private static a a(int i, int i2, c0 c0Var) {
        switch (i) {
            case 1718776947:
                return g.d(i2, c0Var);
            case 1751742049:
                return c.b(c0Var);
            case 1752331379:
                return d.c(c0Var);
            case 1852994675:
                return h.a(c0Var);
            default:
                return null;
        }
    }

    public static f c(int i, c0 c0Var) {
        y0.a aVar = new y0.a();
        int iJ = c0Var.j();
        int iB = -2;
        while (c0Var.a() > 8) {
            int iD = c0Var.D();
            int iG = c0Var.g() + c0Var.D();
            c0Var.e0(iG);
            a aVarC = iD == 1414744396 ? c(c0Var.D(), c0Var) : a(iD, iB, c0Var);
            if (aVarC != null) {
                if (aVarC.getType() == 1752331379) {
                    iB = ((d) aVarC).b();
                }
                aVar.i(aVarC);
            }
            c0Var.f0(iG);
            c0Var.e0(iJ);
        }
        return new f(i, aVar.m());
    }

    public <T extends a> T b(Class<T> cls) {
        i3 i3VarJ = this.a.j();
        while (i3VarJ.hasNext()) {
            T t = (T) i3VarJ.next();
            if (t.getClass() == cls) {
                return t;
            }
        }
        return null;
    }

    @Override // l7.a
    public int getType() {
        return this.b;
    }
}
