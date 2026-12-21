package com.disney.wdpro.midichlorian;

import com.disney.wdpro.dlog.DLog;
import com.google.common.base.Preconditions;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Singleton
public class InvocationCache {
    private final CacheLoader<Invocation, Object> cacheLoader;
    private final ConcurrentMap<String, LoadingCache> cacheRegionMap = new ConcurrentHashMap(16);
    private final CacheSpec regionsSpec;

    @Inject
    public InvocationCache(CacheLoader<Invocation, Object> cacheLoader, CacheSpec cacheSpec) {
        this.cacheLoader = (CacheLoader) Preconditions.checkNotNull(cacheLoader, "The cacheLoader cannot be null");
        this.regionsSpec = (CacheSpec) Preconditions.checkNotNull(cacheSpec, "The regions spec cannot be null");
    }

    <T> T get(Invocation invocation) throws ExecutionException {
        Preconditions.checkNotNull(invocation, "The invocation name cannot be null");
        String cacheRegionName = invocation.getCacheRegionName();
        LoadingCache<Invocation, ?> region = getRegion(cacheRegionName);
        DLog.v("Cache region before: '%s' stats: %s", new Object[]{cacheRegionName, region.stats()});
        T t = (T) region.get(invocation);
        DLog.v("Cache region  after: '%s' stats: %s", new Object[]{cacheRegionName, region.stats()});
        return t;
    }

    private synchronized LoadingCache<Invocation, ?> getRegion(String str) {
        LoadingCache<Invocation, ?> loadingCacheBuild;
        loadingCacheBuild = this.cacheRegionMap.get(str);
        if (loadingCacheBuild == null) {
            loadingCacheBuild = CacheBuilder.from(this.regionsSpec.getRegionSpec(str)).recordStats().build(this.cacheLoader);
            this.cacheRegionMap.put(str, loadingCacheBuild);
        }
        return loadingCacheBuild;
    }

    public void invalidateAll() {
        Iterator<LoadingCache> it = this.cacheRegionMap.values().iterator();
        while (it.hasNext()) {
            it.next().invalidateAll();
        }
        DLog.v("Cache evict all", new Object[0]);
    }

    void invalidate(Invocation invocation) {
        Preconditions.checkNotNull(invocation, "the invocation cannot be null");
        String cacheRegionName = invocation.getCacheRegionName();
        if (this.cacheRegionMap.containsKey(cacheRegionName)) {
            this.cacheRegionMap.get(cacheRegionName).invalidate(invocation);
        } else {
            DLog.w("Cache region name %s is unknown", new Object[]{cacheRegionName});
        }
        DLog.v("Cache invalidated for invocation %s in region %s", new Object[]{invocation, cacheRegionName});
    }

    void invalidateEvictRegions(Invocation invocation) {
        Preconditions.checkNotNull(invocation, "the invocation cannot be null");
        for (String str : invocation.getEvictCacheRegionNames()) {
            if (this.cacheRegionMap.containsKey(str)) {
                LoadingCache loadingCache = this.cacheRegionMap.get(str);
                loadingCache.invalidateAll();
                DLog.v("Cache evicting region: '%s' stats: %s", new Object[]{str, loadingCache.stats()});
            } else {
                DLog.w("Cache region name %s is unknown", new Object[]{str});
            }
        }
    }
}
