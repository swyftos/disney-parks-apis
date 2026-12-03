package p101u2;

import B2.a;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: BaseAnimatableValue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
abstract class n<V, O> implements m<V, O> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final List<a<V>> f20262a;

    n(V v4) {
        this(Collections.singletonList(new a(v4)));
    }

    @Override // p101u2.m
    public List<a<V>> b() {
        return this.f20262a;
    }

    @Override // p101u2.m
    public boolean isStatic() {
        return this.f20262a.isEmpty() || (this.f20262a.size() == 1 && this.f20262a.get(0).h());
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.f20262a.isEmpty()) {
            sb.append("values=");
            sb.append(Arrays.toString(this.f20262a.toArray()));
        }
        return sb.toString();
    }

    n(List<a<V>> list) {
        this.f20262a = list;
    }
}
