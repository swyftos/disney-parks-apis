package p087r2;

import B2.a;
import B2.b;
import B2.c;
import java.util.Collections;

/* JADX INFO: compiled from: ValueCallbackKeyframeAnimation.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class p<K, A> extends a<K, A> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final b<A> f19737i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final A f19738j;

    public p(c<A> cVar) {
        this(cVar, null);
    }

    @Override // p087r2.a
    float c() {
        return 1.0f;
    }

    @Override // p087r2.a
    public A h() {
        c<A> cVar = this.f19693e;
        A a5 = this.f19738j;
        return cVar.b(0.0f, 0.0f, a5, a5, f(), f(), f());
    }

    @Override // p087r2.a
    A i(a<K> aVar, float f5) {
        return h();
    }

    @Override // p087r2.a
    public void k() {
        if (this.f19693e != null) {
            super.k();
        }
    }

    @Override // p087r2.a
    public void m(float f5) {
        this.f19692d = f5;
    }

    public p(c<A> cVar, A a5) {
        super(Collections.EMPTY_LIST);
        this.f19737i = new b<>();
        n(cVar);
        this.f19738j = a5;
    }
}
