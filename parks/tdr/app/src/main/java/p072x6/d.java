package p072x6;

import S.j;
import java.util.Collection;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p068w6.b;

/* JADX INFO: compiled from: PreCachingAlgorithmDecorator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class d<T extends b> extends p072x6.a<T> {
    private final b<T> b;
    private final j<Integer, Set<? extends p068w6.a<T>>> c = new j<>(5);
    private final ReadWriteLock d = new ReentrantReadWriteLock();
    private final Executor e = Executors.newCachedThreadPool();

    /* JADX INFO: compiled from: PreCachingAlgorithmDecorator.java */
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
            d.this.j(this.a);
        }
    }

    public d(b<T> bVar) {
        this.b = bVar;
    }

    private void i() {
        this.c.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Set<? extends p068w6.a<T>> j(int i) {
        this.d.readLock().lock();
        Set<? extends p068w6.a<T>> setF = (Set) this.c.d(Integer.valueOf(i));
        this.d.readLock().unlock();
        if (setF == null) {
            this.d.writeLock().lock();
            setF = (Set) this.c.d(Integer.valueOf(i));
            if (setF == null) {
                setF = this.b.f(i);
                this.c.e(Integer.valueOf(i), setF);
            }
            this.d.writeLock().unlock();
        }
        return setF;
    }

    @Override // p072x6.b
    public Collection<T> a() {
        return this.b.a();
    }

    @Override // p072x6.b
    public boolean c(Collection<T> collection) {
        boolean zC = this.b.c(collection);
        if (zC) {
            i();
        }
        return zC;
    }

    @Override // p072x6.b
    public void d() {
        this.b.d();
        i();
    }

    @Override // p072x6.b
    public Set<? extends p068w6.a<T>> f(float f) {
        int i = (int) f;
        Set<? extends p068w6.a<T>> setJ = j(i);
        int i2 = i + 1;
        if (this.c.d(Integer.valueOf(i2)) == null) {
            this.e.execute(new a(i2));
        }
        int i3 = i - 1;
        if (this.c.d(Integer.valueOf(i3)) == null) {
            this.e.execute(new a(i3));
        }
        return setJ;
    }

    @Override // p072x6.b
    public int g() {
        return this.b.g();
    }
}
