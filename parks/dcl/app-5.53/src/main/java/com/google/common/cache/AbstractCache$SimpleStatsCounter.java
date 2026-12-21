package com.google.common.cache;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class AbstractCache$SimpleStatsCounter implements AbstractCache$StatsCounter {
    private final LongAddable hitCount = LongAddables.create();
    private final LongAddable missCount = LongAddables.create();
    private final LongAddable loadSuccessCount = LongAddables.create();
    private final LongAddable loadExceptionCount = LongAddables.create();
    private final LongAddable totalLoadTime = LongAddables.create();
    private final LongAddable evictionCount = LongAddables.create();

    private static long negativeToMaxValue(long value) {
        if (value >= 0) {
            return value;
        }
        return Long.MAX_VALUE;
    }

    @Override // com.google.common.cache.AbstractCache$StatsCounter
    public void recordHits(int count) {
        this.hitCount.add(count);
    }

    @Override // com.google.common.cache.AbstractCache$StatsCounter
    public void recordMisses(int count) {
        this.missCount.add(count);
    }

    @Override // com.google.common.cache.AbstractCache$StatsCounter
    public void recordLoadSuccess(long loadTime) {
        this.loadSuccessCount.increment();
        this.totalLoadTime.add(loadTime);
    }

    @Override // com.google.common.cache.AbstractCache$StatsCounter
    public void recordLoadException(long loadTime) {
        this.loadExceptionCount.increment();
        this.totalLoadTime.add(loadTime);
    }

    @Override // com.google.common.cache.AbstractCache$StatsCounter
    public void recordEviction() {
        this.evictionCount.increment();
    }

    @Override // com.google.common.cache.AbstractCache$StatsCounter
    public CacheStats snapshot() {
        return new CacheStats(negativeToMaxValue(this.hitCount.sum()), negativeToMaxValue(this.missCount.sum()), negativeToMaxValue(this.loadSuccessCount.sum()), negativeToMaxValue(this.loadExceptionCount.sum()), negativeToMaxValue(this.totalLoadTime.sum()), negativeToMaxValue(this.evictionCount.sum()));
    }

    public void incrementBy(AbstractCache$StatsCounter other) {
        CacheStats cacheStatsSnapshot = other.snapshot();
        this.hitCount.add(cacheStatsSnapshot.hitCount());
        this.missCount.add(cacheStatsSnapshot.missCount());
        this.loadSuccessCount.add(cacheStatsSnapshot.loadSuccessCount());
        this.loadExceptionCount.add(cacheStatsSnapshot.loadExceptionCount());
        this.totalLoadTime.add(cacheStatsSnapshot.totalLoadTime());
        this.evictionCount.add(cacheStatsSnapshot.evictionCount());
    }
}
