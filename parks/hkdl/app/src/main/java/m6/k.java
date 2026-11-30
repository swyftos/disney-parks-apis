package m6;

import android.util.SparseArray;
import z5.o0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class k {
    private final SparseArray<o0> a = new SparseArray<>();

    public o0 a(int i) {
        o0 o0Var = this.a.get(i);
        if (o0Var != null) {
            return o0Var;
        }
        o0 o0Var2 = new o0(9223372036854775806L);
        this.a.put(i, o0Var2);
        return o0Var2;
    }

    public void b() {
        this.a.clear();
    }
}
