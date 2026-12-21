package p212q2;

import A2.a;
import A2.b;
import A2.c;
import java.util.Collections;

/* JADX INFO: compiled from: ValueCallbackKeyframeAnimation.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class p<K, A> extends a<K, A> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final b<A> f50334i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final A f50335j;

    public p(c<A> cVar) {
        this(cVar, null);
    }

    @Override // p212q2.a
    float c() {
        return 1.0f;
    }

    @Override // p212q2.a
    public A h() {
        c<A> cVar = this.f50290e;
        A a10 = this.f50335j;
        return cVar.b(0.0f, 0.0f, a10, a10, f(), f(), f());
    }

    @Override // p212q2.a
    A i(a<K> aVar, float f10) {
        return h();
    }

    @Override // p212q2.a
    public void k() {
        if (this.f50290e != null) {
            super.k();
        }
    }

    @Override // p212q2.a
    public void m(float f10) {
        this.f50289d = f10;
    }

    public p(c<A> cVar, A a10) {
        super(Collections.EMPTY_LIST);
        this.f50334i = new b<>();
        n(cVar);
        this.f50335j = a10;
    }
}
