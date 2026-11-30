package com.disney.wdpro.midichlorian;

import com.google.common.base.p;
import com.google.common.cache.d;
import com.google.common.cache.g;
import com.google.common.cache.j;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
@Singleton
public class InvocationCache {
    private final g<Invocation, Object> cacheLoader;
    private final ConcurrentMap<String, j> cacheRegionMap = new ConcurrentHashMap(16);
    private final CacheSpec regionsSpec;

    @Inject
    public InvocationCache(g<Invocation, Object> gVar, CacheSpec cacheSpec) {
        this.cacheLoader = (g) p.t(gVar, "The cacheLoader cannot be null");
        this.regionsSpec = (CacheSpec) p.t(cacheSpec, "The regions spec cannot be null");
    }

    private synchronized j<Invocation, ?> getRegion(String str) {
        j<Invocation, ?> jVarB;
        jVarB = this.cacheRegionMap.get(str);
        if (jVarB == null) {
            jVarB = d.i(this.regionsSpec.getRegionSpec(str)).D().b(this.cacheLoader);
            this.cacheRegionMap.put(str, jVarB);
        }
        return jVarB;
    }

    <T> T get(Invocation invocation) throws ExecutionException {
        p.t(invocation, "The invocation name cannot be null");
        j<Invocation, ?> region = getRegion(invocation.getCacheRegionName());
        region.d();
        T t = (T) region.get(invocation);
        region.d();
        return t;
    }

    void invalidate(Invocation invocation) {
        p.t(invocation, "the invocation cannot be null");
        String cacheRegionName = invocation.getCacheRegionName();
        if (this.cacheRegionMap.containsKey(cacheRegionName)) {
            this.cacheRegionMap.get(cacheRegionName).f(invocation);
        }
    }

    public void invalidateAll() {
        Iterator<j> it = this.cacheRegionMap.values().iterator();
        while (it.hasNext()) {
            it.next().c();
        }
    }

    void invalidateEvictRegions(Invocation invocation) {
        p.t(invocation, "the invocation cannot be null");
        for (String str : invocation.getEvictCacheRegionNames()) {
            if (this.cacheRegionMap.containsKey(str)) {
                j jVar = this.cacheRegionMap.get(str);
                jVar.c();
                jVar.d();
            }
        }
    }
}
