package ce;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
abstract class p<V, O> implements o<V, O> {
    final List<je.a<V>> a;

    p(List<je.a<V>> list) {
        this.a = list;
    }

    @Override // ce.o
    public List<je.a<V>> i() {
        return this.a;
    }

    @Override // ce.o
    public boolean isStatic() {
        return this.a.isEmpty() || (this.a.size() == 1 && this.a.get(0).i());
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
