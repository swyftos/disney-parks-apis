package dl0;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class m<T> implements j<T> {
    private static final Object c = new Object();
    private volatile j<T> a;
    private volatile Object b = c;

    private m(j<T> jVar) {
        this.a = jVar;
    }

    public static <T> j<T> a(j<T> jVar) {
        return ((jVar instanceof m) || (jVar instanceof d)) ? jVar : new m((j) i.b(jVar));
    }

    @Override // javax.inject.Provider
    public T get() {
        T t = (T) this.b;
        if (t != c) {
            return t;
        }
        j<T> jVar = this.a;
        if (jVar == null) {
            return (T) this.b;
        }
        T t2 = jVar.get();
        this.b = t2;
        this.a = null;
        return t2;
    }
}
