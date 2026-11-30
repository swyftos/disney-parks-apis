package jr;

import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import jm0.e;
import jm0.j;
import ms.l;

/* JADX INFO: loaded from: classes33.dex */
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
