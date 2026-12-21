package androidx.room;

/* JADX INFO: compiled from: EntityInsertionAdapter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class b<T> extends m {
    public b(f fVar) {
        super(fVar);
    }

    protected abstract void g(S1.f fVar, T t10);

    public final void h(T t10) {
        S1.f fVarA = a();
        try {
            g(fVarA, t10);
            fVarA.i0();
        } finally {
            f(fVarA);
        }
    }
}
