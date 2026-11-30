package lv;

import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import tk0.j;
import yr.l;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class g implements tk0.e<f> {
    private final j<MAAssetCache<l>> assetCacheProvider;

    private g(j<MAAssetCache<l>> jVar) {
        this.assetCacheProvider = jVar;
    }

    public static g a(j<MAAssetCache<l>> jVar) {
        return new g(jVar);
    }

    public static f c(MAAssetCache<l> mAAssetCache) {
        return new f(mAAssetCache);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c((MAAssetCache) this.assetCacheProvider.get());
    }
}
