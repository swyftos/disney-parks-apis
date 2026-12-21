package com.go.disney.disneycruise.cache;

import java.util.concurrent.TimeUnit;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class CacheControl {
    private static final long DEFAULT_CACHE_DURATION = TimeUnit.MINUTES.toMillis(5);
    private long cacheDuration = DEFAULT_CACHE_DURATION;
    private long cacheTime;

    @Inject
    public CacheControl() {
    }

    public long getCacheDuration() {
        return this.cacheDuration;
    }

    public void setCacheDuration(long j) {
        this.cacheDuration = j;
    }

    public long getCacheTime() {
        return this.cacheTime;
    }

    public void validateCache() {
        this.cacheTime = System.currentTimeMillis();
    }

    public void invalidateCache() {
        this.cacheTime = 0L;
    }

    public boolean isCacheValid() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.cacheTime;
        if (jCurrentTimeMillis < 0) {
            jCurrentTimeMillis = 0;
        }
        return jCurrentTimeMillis > 0 && jCurrentTimeMillis < this.cacheDuration;
    }
}
