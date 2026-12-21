package C5;

/* JADX INFO: compiled from: OptionalProvider.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class y<T> implements p007a6.b<T>, p007a6.a<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final p007a6.a.InterfaceC0174a<Object> f1074c = new p007a6.a.InterfaceC0174a() { // from class: C5.v
        @Override // p007a6.a.InterfaceC0174a
        public final void a(p007a6.b bVar) {
            y.d(bVar);
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final p007a6.b<Object> f1075d = new p007a6.b() { // from class: C5.w
        @Override // p007a6.b
        public final Object get() {
            return y.b();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private p007a6.a.InterfaceC0174a<T> f1076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile p007a6.b<T> f1077b;

    private y(p007a6.a.InterfaceC0174a<T> interfaceC0174a, p007a6.b<T> bVar) {
        this.f1076a = interfaceC0174a;
        this.f1077b = bVar;
    }

    public static /* synthetic */ Object b() {
        return null;
    }

    public static /* synthetic */ void c(p007a6.a.InterfaceC0174a interfaceC0174a, p007a6.a.InterfaceC0174a interfaceC0174a2, p007a6.b bVar) {
        interfaceC0174a.a(bVar);
        interfaceC0174a2.a(bVar);
    }

    static <T> y<T> e() {
        return new y<>(f1074c, f1075d);
    }

    static <T> y<T> f(p007a6.b<T> bVar) {
        return new y<>(null, bVar);
    }

    @Override // p007a6.a
    public void a(final p007a6.a.InterfaceC0174a<T> interfaceC0174a) {
        p007a6.b<T> bVar;
        p007a6.b<T> bVar2;
        p007a6.b<T> bVar3 = this.f1077b;
        p007a6.b<Object> bVar4 = f1075d;
        if (bVar3 != bVar4) {
            interfaceC0174a.a(bVar3);
            return;
        }
        synchronized (this) {
            bVar = this.f1077b;
            if (bVar != bVar4) {
                bVar2 = bVar;
            } else {
                final p007a6.a.InterfaceC0174a<T> interfaceC0174a2 = this.f1076a;
                this.f1076a = new p007a6.a.InterfaceC0174a() { // from class: C5.x
                    @Override // p007a6.a.InterfaceC0174a
                    public final void a(p007a6.b bVar5) {
                        y.c(interfaceC0174a2, interfaceC0174a, bVar5);
                    }
                };
                bVar2 = null;
            }
        }
        if (bVar2 != null) {
            interfaceC0174a.a(bVar);
        }
    }

    void g(p007a6.b<T> bVar) {
        p007a6.a.InterfaceC0174a<T> interfaceC0174a;
        if (this.f1077b != f1075d) {
            throw new IllegalStateException("provide() can be called only once.");
        }
        synchronized (this) {
            interfaceC0174a = this.f1076a;
            this.f1076a = null;
            this.f1077b = bVar;
        }
        interfaceC0174a.a(bVar);
    }

    @Override // p007a6.b
    public T get() {
        return this.f1077b.get();
    }

    public static /* synthetic */ void d(p007a6.b bVar) {
    }
}
