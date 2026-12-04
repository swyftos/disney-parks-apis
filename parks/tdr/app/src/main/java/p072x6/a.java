package p072x6;

import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p068w6.b;

/* JADX INFO: compiled from: AbstractAlgorithm.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class a<T extends b> implements b<T> {
    private final ReadWriteLock a = new ReentrantReadWriteLock();

    @Override // p072x6.b
    public void lock() {
        this.a.writeLock().lock();
    }

    @Override // p072x6.b
    public void unlock() {
        this.a.writeLock().unlock();
    }
}
