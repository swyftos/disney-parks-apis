package xd;

import java.util.Collections;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class q<K, A> extends a<K, A> {
    private final A i;

    public q(je.c<A> cVar) {
        this(cVar, null);
    }

    @Override // xd.a
    float c() {
        return 1.0f;
    }

    @Override // xd.a
    public A h() {
        je.c<A> cVar = this.e;
        A a = this.i;
        return cVar.b(0.0f, 0.0f, a, a, f(), f(), f());
    }

    @Override // xd.a
    A i(je.a<K> aVar, float f) {
        return h();
    }

    @Override // xd.a
    public void l() {
        if (this.e != null) {
            super.l();
        }
    }

    @Override // xd.a
    public void n(float f) {
        this.d = f;
    }

    public q(je.c<A> cVar, A a) {
        super(Collections.EMPTY_LIST);
        o(cVar);
        this.i = a;
    }
}
