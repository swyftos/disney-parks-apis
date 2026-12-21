package F;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: ArrayRingBuffer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f1963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayDeque<T> f1964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f1965c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final b<T> f1966d;

    public a(int i10, b<T> bVar) {
        this.f1963a = i10;
        this.f1964b = new ArrayDeque<>(i10);
        this.f1966d = bVar;
    }

    public T a() {
        T tRemoveLast;
        synchronized (this.f1965c) {
            tRemoveLast = this.f1964b.removeLast();
        }
        return tRemoveLast;
    }

    public void b(T t10) {
        T tA;
        synchronized (this.f1965c) {
            try {
                tA = this.f1964b.size() >= this.f1963a ? a() : null;
                this.f1964b.addFirst(t10);
            } catch (Throwable th) {
                throw th;
            }
        }
        b<T> bVar = this.f1966d;
        if (bVar == null || tA == null) {
            return;
        }
        bVar.a(tA);
    }

    public boolean c() {
        boolean zIsEmpty;
        synchronized (this.f1965c) {
            zIsEmpty = this.f1964b.isEmpty();
        }
        return zIsEmpty;
    }
}
