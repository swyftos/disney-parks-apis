package com.google.common.collect;

import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public interface x1<R, C, V> {

    public interface a<R, C, V> {
        C a();

        R b();

        V getValue();
    }

    V a(R r, C c, V v);

    Map<R, Map<C, V>> b();

    boolean c(Object obj, Object obj2);

    Set<a<R, C, V>> d();

    Map<C, V> e(R r);

    V get(Object obj, Object obj2);

    V remove(Object obj, Object obj2);

    int size();
}
