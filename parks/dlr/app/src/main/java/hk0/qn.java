package hk0;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qn extends sk {
    public qn(Runnable runnable) {
        super(runnable);
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        return "RunnableDisposable(disposed=" + c() + ", " + get() + ")";
    }
}
