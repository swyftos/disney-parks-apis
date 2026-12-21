package E3;

import Q3.k;

/* JADX INFO: compiled from: SimpleResource.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class b<T> implements p317y3.c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final T f1842a;

    public b(T t10) {
        this.f1842a = (T) k.d(t10);
    }

    @Override // p317y3.c
    public Class<T> c() {
        return (Class<T>) this.f1842a.getClass();
    }

    @Override // p317y3.c
    public final int d() {
        return 1;
    }

    @Override // p317y3.c
    public final T get() {
        return this.f1842a;
    }

    @Override // p317y3.c
    public void b() {
    }
}
