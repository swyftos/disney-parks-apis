package hc0;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
class b0<T> implements sc0.b<T> {
    private static final sc0.a<Object> c = new sc0.a() { // from class: hc0.z
        @Override // sc0.a
        public final void a(sc0.b bVar) {
            b0.b(bVar);
        }
    };
    private static final sc0.b<Object> d = new sc0.b() { // from class: hc0.a0
        @Override // sc0.b
        public final Object get() {
            return b0.a();
        }
    };
    private sc0.a<T> a;
    private volatile sc0.b<T> b;

    private b0(sc0.a<T> aVar, sc0.b<T> bVar) {
        this.a = aVar;
        this.b = bVar;
    }

    public static /* synthetic */ Object a() {
        return null;
    }

    public static /* synthetic */ void b(sc0.b bVar) {
    }

    static <T> b0<T> c() {
        return new b0<>(c, d);
    }

    void d(sc0.b<T> bVar) {
        sc0.a<T> aVar;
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

    @Override // sc0.b
    public T get() {
        return this.b.get();
    }
}
