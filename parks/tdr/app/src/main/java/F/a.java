package F;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: ArrayRingBuffer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayDeque<T> f863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f864c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final b<T> f865d;

    public a(int i5, b<T> bVar) {
        this.f862a = i5;
        this.f863b = new ArrayDeque<>(i5);
        this.f865d = bVar;
    }

    public T a() {
        T tRemoveLast;
        synchronized (this.f864c) {
            tRemoveLast = this.f863b.removeLast();
        }
        return tRemoveLast;
    }

    public void b(T t5) {
        T tA;
        synchronized (this.f864c) {
            try {
                tA = this.f863b.size() >= this.f862a ? a() : null;
                this.f863b.addFirst(t5);
            } catch (Throwable th) {
                throw th;
            }
        }
        b<T> bVar = this.f865d;
        if (bVar == null || tA == null) {
            return;
        }
        bVar.a(tA);
    }

    public boolean c() {
        boolean zIsEmpty;
        synchronized (this.f864c) {
            zIsEmpty = this.f863b.isEmpty();
        }
        return zIsEmpty;
    }
}
