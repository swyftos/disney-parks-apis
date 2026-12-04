package androidx.test.espresso.core.internal.deps.guava.cache;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public interface Cache<K, V> {
    V getIfPresent(Object obj);

    void invalidateAll();

    void put(K k, V v);
}
