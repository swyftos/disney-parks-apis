package kd;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
public class k<T> implements j<T> {
    private final g<T> a;
    private final Object[] b;

    public k(g<T> gVar, Object... objArr) {
        this.a = gVar;
        this.b = objArr;
    }

    @Override // kd.j
    public T a(c cVar) {
        return this.a.a(this.b);
    }
}
