package F5;

/* JADX INFO: compiled from: OptionalProvider.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
class y<T> implements p008d6.b<T>, p008d6.a<T> {
    private static final p008d6.a.InterfaceC0079a<Object> c = new p008d6.a.InterfaceC0079a() { // from class: F5.v
        @Override // p008d6.a.InterfaceC0079a
        public final void a(p008d6.b bVar) {
            y.d(bVar);
        }
    };
    private static final p008d6.b<Object> d = new p008d6.b() { // from class: F5.w
        @Override // p008d6.b
        public final Object get() {
            return y.b();
        }
    };
    private p008d6.a.InterfaceC0079a<T> a;
    private volatile p008d6.b<T> b;

    private y(p008d6.a.InterfaceC0079a<T> interfaceC0079a, p008d6.b<T> bVar) {
        this.a = interfaceC0079a;
        this.b = bVar;
    }

    public static /* synthetic */ Object b() {
        return null;
    }

    public static /* synthetic */ void c(p008d6.a.InterfaceC0079a interfaceC0079a, p008d6.a.InterfaceC0079a interfaceC0079a2, p008d6.b bVar) {
        interfaceC0079a.a(bVar);
        interfaceC0079a2.a(bVar);
    }

    static <T> y<T> e() {
        return new y<>(c, d);
    }

    static <T> y<T> f(p008d6.b<T> bVar) {
        return new y<>(null, bVar);
    }

    @Override // p008d6.a
    public void a(final p008d6.a.InterfaceC0079a<T> interfaceC0079a) {
        p008d6.b<T> bVar;
        p008d6.b<T> bVar2;
        p008d6.b<T> bVar3 = this.b;
        p008d6.b<Object> bVar4 = d;
        if (bVar3 != bVar4) {
            interfaceC0079a.a(bVar3);
            return;
        }
        synchronized (this) {
            bVar = this.b;
            if (bVar != bVar4) {
                bVar2 = bVar;
            } else {
                final p008d6.a.InterfaceC0079a<T> interfaceC0079a2 = this.a;
                this.a = new p008d6.a.InterfaceC0079a() { // from class: F5.x
                    @Override // p008d6.a.InterfaceC0079a
                    public final void a(p008d6.b bVar5) {
                        y.c(interfaceC0079a2, interfaceC0079a, bVar5);
                    }
                };
                bVar2 = null;
            }
        }
        if (bVar2 != null) {
            interfaceC0079a.a(bVar);
        }
    }

    void g(p008d6.b<T> bVar) {
        p008d6.a.InterfaceC0079a<T> interfaceC0079a;
        if (this.b != d) {
            throw new IllegalStateException("provide() can be called only once.");
        }
        synchronized (this) {
            interfaceC0079a = this.a;
            this.a = null;
            this.b = bVar;
        }
        interfaceC0079a.a(bVar);
    }

    @Override // p008d6.b
    public T get() {
        return this.b.get();
    }

    public static /* synthetic */ void d(p008d6.b bVar) {
    }
}
