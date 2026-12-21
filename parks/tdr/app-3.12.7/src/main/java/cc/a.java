package cc;

import java.util.AbstractQueue;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReferenceArray;
import rx.internal.util.unsafe.j;

/* JADX INFO: compiled from: AtomicReferenceArrayQueue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
abstract class a<E> extends AbstractQueue<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final AtomicReferenceArray<E> f23316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final int f23317b;

    public a(int i10) {
        int iA = j.a(i10);
        this.f23317b = iA - 1;
        this.f23316a = new AtomicReferenceArray<>(iA);
    }

    protected final int a(long j10) {
        return this.f23317b & ((int) j10);
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    protected final int d(long j10, int i10) {
        return ((int) j10) & i10;
    }

    protected final E g(int i10) {
        return h(this.f23316a, i10);
    }

    protected final E h(AtomicReferenceArray<E> atomicReferenceArray, int i10) {
        return atomicReferenceArray.get(i10);
    }

    protected final void i(AtomicReferenceArray<E> atomicReferenceArray, int i10, E e10) {
        atomicReferenceArray.lazySet(i10, e10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        throw new UnsupportedOperationException();
    }
}
