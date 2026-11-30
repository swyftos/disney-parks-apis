package dl0;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class c<T> implements e<T> {
    private j<T> a;

    public static <T> void a(j<T> jVar, j<T> jVar2) {
        b((c) jVar, jVar2);
    }

    private static <T> void b(c<T> cVar, j<T> jVar) {
        i.b(jVar);
        if (((c) cVar).a != null) {
            throw new IllegalStateException();
        }
        ((c) cVar).a = jVar;
    }

    @Override // javax.inject.Provider
    public T get() {
        j<T> jVar = this.a;
        if (jVar != null) {
            return jVar.get();
        }
        throw new IllegalStateException();
    }
}
