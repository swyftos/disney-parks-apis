package com.google.maps.android.clustering.algo;

import java.util.Collection;
import java.util.Set;
import ld0.b;

/* JADX INFO: loaded from: classes36.dex */
public interface b<T extends ld0.b> {
    boolean a(T t);

    boolean b(T t);

    boolean c(Collection<T> collection);

    int d();

    boolean e(Collection<T> collection);

    void f();

    Collection<T> getItems();

    Set<? extends ld0.a<T>> h(float f);

    void lock();

    void unlock();
}
