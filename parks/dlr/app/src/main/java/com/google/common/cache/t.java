package com.google.common.cache;

import java.util.AbstractMap;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class t<K, V> extends AbstractMap.SimpleImmutableEntry<K, V> {
    private static final long serialVersionUID = 0;
    private final r a;

    private t(K k, V v, r rVar) {
        super(k, v);
        this.a = (r) com.google.common.base.s.s(rVar);
    }

    public static <K, V> t<K, V> a(K k, V v, r rVar) {
        return new t<>(k, v, rVar);
    }
}
