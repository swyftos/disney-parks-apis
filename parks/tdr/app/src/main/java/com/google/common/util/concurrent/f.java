package com.google.common.util.concurrent;

import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: ListenableFuture.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface f<V> extends Future<V> {
    void b(Runnable runnable, Executor executor);
}
