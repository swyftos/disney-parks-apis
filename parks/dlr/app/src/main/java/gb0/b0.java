package gb0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
class b0<T> implements rb0.b<T> {
    private static final rb0.a<Object> c = new rb0.a() { // from class: gb0.z
        @Override // rb0.a
        public final void a(rb0.b bVar) {
            b0.b(bVar);
        }
    };
    private static final rb0.b<Object> d = new rb0.b() { // from class: gb0.a0
        @Override // rb0.b
        public final Object get() {
            return b0.a();
        }
    };
    private rb0.a<T> a;
    private volatile rb0.b<T> b;

    private b0(rb0.a<T> aVar, rb0.b<T> bVar) {
        this.a = aVar;
        this.b = bVar;
    }

    public static /* synthetic */ Object a() {
        return null;
    }

    public static /* synthetic */ void b(rb0.b bVar) {
    }

    static <T> b0<T> c() {
        return new b0<>(c, d);
    }

    void d(rb0.b<T> bVar) {
        rb0.a<T> aVar;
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

    @Override // rb0.b
    public T get() {
        return this.b.get();
    }
}
