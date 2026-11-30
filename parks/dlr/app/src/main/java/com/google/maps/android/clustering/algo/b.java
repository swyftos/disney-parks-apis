package com.google.maps.android.clustering.algo;

import dc0.b;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public interface b<T extends dc0.b> {
    boolean a(T t);

    boolean b(T t);

    boolean c(Collection<T> collection);

    int d();

    boolean e(Collection<T> collection);

    void f();

    Collection<T> getItems();

    Set<? extends dc0.a<T>> h(float f);

    void lock();

    void unlock();
}
