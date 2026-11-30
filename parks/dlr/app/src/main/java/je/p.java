package je;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
abstract class p<V, O> implements o<V, O> {
    final List<qe.a<V>> a;

    p(List<qe.a<V>> list) {
        this.a = list;
    }

    @Override // je.o
    public boolean isStatic() {
        return this.a.isEmpty() || (this.a.size() == 1 && this.a.get(0).i());
    }

    @Override // je.o
    public List<qe.a<V>> q() {
        return this.a;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (!this.a.isEmpty()) {
            sb2.append("values=");
            sb2.append(Arrays.toString(this.a.toArray()));
        }
        return sb2.toString();
    }
}
