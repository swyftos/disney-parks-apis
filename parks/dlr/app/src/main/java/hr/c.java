package hr;

import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import tk0.e;
import tk0.j;
import yr.l;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class c implements e<b> {
    private final j<MAAssetCache<l>> assetCacheProvider;
    private final j<yq.c> externalDeeplinkCacheProvider;

    private c(j<MAAssetCache<l>> jVar, j<yq.c> jVar2) {
        this.assetCacheProvider = jVar;
        this.externalDeeplinkCacheProvider = jVar2;
    }

    public static c a(j<MAAssetCache<l>> jVar, j<yq.c> jVar2) {
        return new c(jVar, jVar2);
    }

    public static b c(MAAssetCache<l> mAAssetCache, yq.c cVar) {
        return new b(mAAssetCache, cVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((MAAssetCache) this.assetCacheProvider.get(), (yq.c) this.externalDeeplinkCacheProvider.get());
    }
}
