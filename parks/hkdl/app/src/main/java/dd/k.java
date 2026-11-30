package dd;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class k<T> implements j<T> {
    private final g<T> a;
    private final Object[] b;

    public k(g<T> gVar, Object... objArr) {
        this.a = gVar;
        this.b = objArr;
    }

    @Override // dd.j
    public T a(c cVar) {
        return this.a.a(this.b);
    }
}
