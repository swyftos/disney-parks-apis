package com.google.common.util.concurrent;

import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes34.dex */
public interface p<V> extends Future<V> {
    void addListener(Runnable runnable, Executor executor);
}
