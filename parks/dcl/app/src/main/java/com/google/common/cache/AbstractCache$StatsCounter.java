package com.google.common.cache;

/* JADX INFO: loaded from: classes6.dex */
public interface AbstractCache$StatsCounter {
    void recordEviction();

    void recordHits(int count);

    void recordLoadException(long loadTime);

    void recordLoadSuccess(long loadTime);

    void recordMisses(int count);

    CacheStats snapshot();
}
