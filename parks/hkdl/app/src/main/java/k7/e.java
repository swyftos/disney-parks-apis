package k7;

import e7.u0;
import x5.w;
import z5.e0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
abstract class e {
    protected final u0 a;

    public static final class a extends w {
        public a(String str) {
            super(str, (Throwable) null, false, 1);
        }
    }

    protected e(u0 u0Var) {
        this.a = u0Var;
    }

    public final boolean a(e0 e0Var, long j) throws w {
        return b(e0Var) && c(e0Var, j);
    }

    protected abstract boolean b(e0 e0Var) throws w;

    protected abstract boolean c(e0 e0Var, long j) throws w;
}
