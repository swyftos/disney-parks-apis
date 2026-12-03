package androidx.room;

/* JADX INFO: compiled from: EntityInsertionAdapter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class b<T> extends m {
    public b(f fVar) {
        super(fVar);
    }

    protected abstract void g(T1.f fVar, T t5);

    public final void h(T t5) {
        T1.f fVarA = a();
        try {
            g(fVarA, t5);
            fVarA.f0();
        } finally {
            f(fVarA);
        }
    }
}
