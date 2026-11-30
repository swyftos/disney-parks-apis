package p7;

import e6.w;
import h6.c0;
import j7.u0;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
abstract class e {
    protected final u0 a;

    public static final class a extends w {
        public a(String str) {
            super(str, null, false, 1);
        }
    }

    protected e(u0 u0Var) {
        this.a = u0Var;
    }

    public final boolean a(c0 c0Var, long j) throws w {
        return b(c0Var) && c(c0Var, j);
    }

    protected abstract boolean b(c0 c0Var) throws w;

    protected abstract boolean c(c0 c0Var, long j) throws w;
}
