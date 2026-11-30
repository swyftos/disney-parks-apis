package com.google.maps.android.clustering.algo;

import androidx.collection.d0;
import dc0.b;
import java.util.Collection;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public class e<T extends dc0.b> extends com.google.maps.android.clustering.algo.a<T> {
    private final b<T> a;
    private final d0<Integer, Set<? extends dc0.a<T>>> b = new d0<>(5);
    private final ReadWriteLock c = new ReentrantReadWriteLock();
    private final Executor d = Executors.newCachedThreadPool();

    private class a implements Runnable {
        private final int a;

        public a(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Thread.sleep((long) ((Math.random() * 500.0d) + 500.0d));
            } catch (InterruptedException unused) {
            }
            e.this.k(this.a);
        }
    }

    public e(b<T> bVar) {
        this.a = bVar;
    }

    private void j() {
        this.b.evictAll();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Set<? extends dc0.a<T>> k(int i) {
        this.c.readLock().lock();
        Set<? extends dc0.a<T>> setH = (Set) this.b.get(Integer.valueOf(i));
        this.c.readLock().unlock();
        if (setH == null) {
            this.c.writeLock().lock();
            setH = (Set) this.b.get(Integer.valueOf(i));
            if (setH == null) {
                setH = this.a.h(i);
                this.b.put(Integer.valueOf(i), setH);
            }
            this.c.writeLock().unlock();
        }
        return setH;
    }

    @Override // com.google.maps.android.clustering.algo.b
    public boolean a(T t) {
        boolean zA = this.a.a(t);
        if (zA) {
            j();
        }
        return zA;
    }

    @Override // com.google.maps.android.clustering.algo.b
    public boolean b(T t) {
        boolean zB = this.a.b(t);
        if (zB) {
            j();
        }
        return zB;
    }

    @Override // com.google.maps.android.clustering.algo.b
    public boolean c(Collection<T> collection) {
        boolean zC = this.a.c(collection);
        if (zC) {
            j();
        }
        return zC;
    }

    @Override // com.google.maps.android.clustering.algo.b
    public int d() {
        return this.a.d();
    }

    @Override // com.google.maps.android.clustering.algo.b
    public boolean e(Collection<T> collection) {
        boolean zE = this.a.e(collection);
        if (zE) {
            j();
        }
        return zE;
    }

    @Override // com.google.maps.android.clustering.algo.b
    public void f() {
        this.a.f();
        j();
    }

    @Override // com.google.maps.android.clustering.algo.b
    public Collection<T> getItems() {
        return this.a.getItems();
    }

    @Override // com.google.maps.android.clustering.algo.b
    public Set<? extends dc0.a<T>> h(float f) {
        int i = (int) f;
        Set<? extends dc0.a<T>> setK = k(i);
        int i2 = i + 1;
        if (this.b.get(Integer.valueOf(i2)) == null) {
            this.d.execute(new a(i2));
        }
        int i3 = i - 1;
        if (this.b.get(Integer.valueOf(i3)) == null) {
            this.d.execute(new a(i3));
        }
        return setK;
    }
}
