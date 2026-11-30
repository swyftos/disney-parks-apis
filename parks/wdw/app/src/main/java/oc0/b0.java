package oc0;

/* JADX INFO: loaded from: classes35.dex */
class b0<T> implements zc0.b<T> {
    private static final zc0.a<Object> c = new zc0.a() { // from class: oc0.z
        @Override // zc0.a
        public final void a(zc0.b bVar) {
            b0.b(bVar);
        }
    };
    private static final zc0.b<Object> d = new zc0.b() { // from class: oc0.a0
        @Override // zc0.b
        public final Object get() {
            return b0.a();
        }
    };
    private zc0.a<T> a;
    private volatile zc0.b<T> b;

    private b0(zc0.a<T> aVar, zc0.b<T> bVar) {
        this.a = aVar;
        this.b = bVar;
    }

    public static /* synthetic */ Object a() {
        return null;
    }

    public static /* synthetic */ void b(zc0.b bVar) {
    }

    static <T> b0<T> c() {
        return new b0<>(c, d);
    }

    void d(zc0.b<T> bVar) {
        zc0.a<T> aVar;
        if (this.b != d) {
            throw new IllegalStateException("provide() can be called only once.");
        }
        synchronized (this) {
            aVar = this.a;
            this.a = null;
            this.b = bVar;
        }
        aVar.a(bVar);
    }

    @Override // zc0.b
    public T get() {
        return this.b.get();
    }
}
