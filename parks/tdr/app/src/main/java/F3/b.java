package F3;

import R3.k;

/* JADX INFO: compiled from: SimpleResource.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class b<T> implements p126z3.c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final T f938a;

    public b(T t5) {
        this.f938a = (T) k.d(t5);
    }

    @Override // p126z3.c
    public Class<T> c() {
        return (Class<T>) this.f938a.getClass();
    }

    @Override // p126z3.c
    public final int d() {
        return 1;
    }

    @Override // p126z3.c
    public final T get() {
        return this.f938a;
    }

    @Override // p126z3.c
    public void b() {
    }
}
