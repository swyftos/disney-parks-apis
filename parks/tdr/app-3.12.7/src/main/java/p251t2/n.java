package p251t2;

import A2.a;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: BaseAnimatableValue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
abstract class n<V, O> implements m<V, O> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final List<a<V>> f51814a;

    n(V v10) {
        this(Collections.singletonList(new a(v10)));
    }

    @Override // p251t2.m
    public List<a<V>> b() {
        return this.f51814a;
    }

    @Override // p251t2.m
    public boolean isStatic() {
        return this.f51814a.isEmpty() || (this.f51814a.size() == 1 && this.f51814a.get(0).h());
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (!this.f51814a.isEmpty()) {
            sb2.append("values=");
            sb2.append(Arrays.toString(this.f51814a.toArray()));
        }
        return sb2.toString();
    }

    n(List<a<V>> list) {
        this.f51814a = list;
    }
}
