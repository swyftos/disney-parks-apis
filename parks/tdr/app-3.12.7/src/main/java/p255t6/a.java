package p255t6;

import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p242s6.b;

/* JADX INFO: compiled from: AbstractAlgorithm.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class a<T extends b> implements b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReadWriteLock f51880a = new ReentrantReadWriteLock();

    @Override // p255t6.b
    public void lock() {
        this.f51880a.writeLock().lock();
    }

    @Override // p255t6.b
    public void unlock() {
        this.f51880a.writeLock().unlock();
    }
}
