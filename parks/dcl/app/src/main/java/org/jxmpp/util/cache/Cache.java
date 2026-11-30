package org.jxmpp.util.cache;

/* JADX INFO: loaded from: classes7.dex */
public interface Cache<K, V> {
    V lookup(K k);

    V put(K k, V v);
}
