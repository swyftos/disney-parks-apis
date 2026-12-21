package p255t6;

import S.j;
import java.util.Collection;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p242s6.b;

/* JADX INFO: compiled from: PreCachingAlgorithmDecorator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class d<T extends b> extends p255t6.a<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b<T> f51889b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j<Integer, Set<? extends p242s6.a<T>>> f51890c = new j<>(5);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ReadWriteLock f51891d = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f51892e = Executors.newCachedThreadPool();

    /* JADX INFO: compiled from: PreCachingAlgorithmDecorator.java */
    private class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f51893a;

        public a(int i10) {
            this.f51893a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Thread.sleep((long) ((Math.random() * 500.0d) + 500.0d));
            } catch (InterruptedException unused) {
            }
            d.this.j(this.f51893a);
        }
    }

    public d(b<T> bVar) {
        this.f51889b = bVar;
    }

    private void i() {
        this.f51890c.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Set<? extends p242s6.a<T>> j(int i10) {
        this.f51891d.readLock().lock();
        Set<? extends p242s6.a<T>> setD = this.f51890c.d(Integer.valueOf(i10));
        this.f51891d.readLock().unlock();
        if (setD == null) {
            this.f51891d.writeLock().lock();
            setD = this.f51890c.d(Integer.valueOf(i10));
            if (setD == null) {
                setD = this.f51889b.f(i10);
                this.f51890c.e(Integer.valueOf(i10), setD);
            }
            this.f51891d.writeLock().unlock();
        }
        return setD;
    }

    @Override // p255t6.b
    public Collection<T> a() {
        return this.f51889b.a();
    }

    @Override // p255t6.b
    public boolean c(Collection<T> collection) {
        boolean zC = this.f51889b.c(collection);
        if (zC) {
            i();
        }
        return zC;
    }

    @Override // p255t6.b
    public void d() {
        this.f51889b.d();
        i();
    }

    @Override // p255t6.b
    public Set<? extends p242s6.a<T>> f(float f10) {
        int i10 = (int) f10;
        Set<? extends p242s6.a<T>> setJ = j(i10);
        int i11 = i10 + 1;
        if (this.f51890c.d(Integer.valueOf(i11)) == null) {
            this.f51892e.execute(new a(i11));
        }
        int i12 = i10 - 1;
        if (this.f51890c.d(Integer.valueOf(i12)) == null) {
            this.f51892e.execute(new a(i12));
        }
        return setJ;
    }

    @Override // p255t6.b
    public int g() {
        return this.f51889b.g();
    }
}
