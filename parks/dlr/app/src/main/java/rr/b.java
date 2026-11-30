package rr;

import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import tk0.e;
import tk0.j;
import yq.c;
import yr.l;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class b implements e<a> {
    private final j<MAAssetCache<l>> assetCacheProvider;
    private final j<c> externalDeeplinkCacheProvider;

    private b(j<MAAssetCache<l>> jVar, j<c> jVar2) {
        this.assetCacheProvider = jVar;
        this.externalDeeplinkCacheProvider = jVar2;
    }

    public static b a(j<MAAssetCache<l>> jVar, j<c> jVar2) {
        return new b(jVar, jVar2);
    }

    public static a c(MAAssetCache<l> mAAssetCache, c cVar) {
        return new a(mAAssetCache, cVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((MAAssetCache) this.assetCacheProvider.get(), (c) this.externalDeeplinkCacheProvider.get());
    }
}
