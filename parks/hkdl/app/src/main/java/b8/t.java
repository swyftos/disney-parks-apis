package b8;

import android.util.SparseArray;
import e7.n0;
import e7.u0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class t implements e7.s {
    private final e7.s a;
    private final s.a b;
    private final SparseArray<v> c = new SparseArray<>();
    private boolean d;

    public t(e7.s sVar, s.a aVar) {
        this.a = sVar;
        this.b = aVar;
    }

    @Override // e7.s
    public u0 d(int i, int i2) {
        if (i2 != 3) {
            this.d = true;
            return this.a.d(i, i2);
        }
        v vVar = this.c.get(i);
        if (vVar != null) {
            return vVar;
        }
        v vVar2 = new v(this.a.d(i, i2), this.b);
        this.c.put(i, vVar2);
        return vVar2;
    }

    @Override // e7.s
    public void k(n0 n0Var) {
        this.a.k(n0Var);
    }

    @Override // e7.s
    public void p() {
        this.a.p();
        if (this.d) {
            for (int i = 0; i < this.c.size(); i++) {
                this.c.valueAt(i).k(true);
            }
        }
    }
}
