package com.google.common.util.concurrent;

/* JADX INFO: compiled from: FutureCallback.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface b<V> {
    void a(Throwable th);

    void onSuccess(V v);
}
