package com.google.maps.android.clustering.algo;

import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import ld0.b;

/* JADX INFO: loaded from: classes36.dex */
public abstract class a<T extends ld0.b> implements b<T> {
    private final ReadWriteLock mLock = new ReentrantReadWriteLock();

    @Override // com.google.maps.android.clustering.algo.b
    public void lock() {
        this.mLock.writeLock().lock();
    }

    @Override // com.google.maps.android.clustering.algo.b
    public void unlock() {
        this.mLock.writeLock().unlock();
    }
}
