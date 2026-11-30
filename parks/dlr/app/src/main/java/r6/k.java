package r6;

import android.util.SparseArray;
import h6.l0;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class k {
    private final SparseArray<l0> a = new SparseArray<>();

    public l0 a(int i) {
        l0 l0Var = this.a.get(i);
        if (l0Var != null) {
            return l0Var;
        }
        l0 l0Var2 = new l0(9223372036854775806L);
        this.a.put(i, l0Var2);
        return l0Var2;
    }

    public void b() {
        this.a.clear();
    }
}
