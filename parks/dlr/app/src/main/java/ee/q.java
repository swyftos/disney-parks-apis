package ee;

import java.util.Collections;

/* JADX INFO: loaded from: classes24.dex */
public class q<K, A> extends a<K, A> {
    private final A i;

    public q(qe.c<A> cVar) {
        this(cVar, null);
    }

    @Override // ee.a
    float c() {
        return 1.0f;
    }

    @Override // ee.a
    public A h() {
        qe.c<A> cVar = this.e;
        A a = this.i;
        return cVar.b(0.0f, 0.0f, a, a, f(), f(), f());
    }

    @Override // ee.a
    A i(qe.a<K> aVar, float f) {
        return h();
    }

    @Override // ee.a
    public void l() {
        if (this.e != null) {
            super.l();
        }
    }

    @Override // ee.a
    public void n(float f) {
        this.d = f;
    }

    public q(qe.c<A> cVar, A a) {
        super(Collections.EMPTY_LIST);
        o(cVar);
        this.i = a;
    }
}
