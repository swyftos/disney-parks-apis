package g8;

import android.util.SparseArray;
import j7.n0;
import j7.u0;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class t implements j7.s {
    private final j7.s a;
    private final s.a b;
    private final SparseArray<v> c = new SparseArray<>();
    private boolean d;

    public t(j7.s sVar, s.a aVar) {
        this.a = sVar;
        this.b = aVar;
    }

    @Override // j7.s
    public void e(n0 n0Var) {
        this.a.e(n0Var);
    }

    @Override // j7.s
    public void endTracks() {
        this.a.endTracks();
        if (this.d) {
            for (int i = 0; i < this.c.size(); i++) {
                this.c.valueAt(i).k(true);
            }
        }
    }

    @Override // j7.s
    public u0 track(int i, int i2) {
        if (i2 != 3) {
            this.d = true;
            return this.a.track(i, i2);
        }
        v vVar = this.c.get(i);
        if (vVar != null) {
            return vVar;
        }
        v vVar2 = new v(this.a.track(i, i2), this.b);
        this.c.put(i, vVar2);
        return vVar2;
    }
}
