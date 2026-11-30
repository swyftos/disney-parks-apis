package vq;

import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import tk0.e;
import tk0.j;
import yr.l;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class b implements e<a> {
    private final j<MAAssetCache<l>> assetCacheProvider;

    private b(j<MAAssetCache<l>> jVar) {
        this.assetCacheProvider = jVar;
    }

    public static b a(j<MAAssetCache<l>> jVar) {
        return new b(jVar);
    }

    public static a c(MAAssetCache<l> mAAssetCache) {
        return new a(mAAssetCache);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((MAAssetCache) this.assetCacheProvider.get());
    }
}
