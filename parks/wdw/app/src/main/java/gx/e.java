package gx;

import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements jm0.e<ModelMapper<ms.u, ks.b>> {
    private final jm0.j<MAAssetCache<ms.l>> assetCacheProvider;
    private final a module;

    private e(a aVar, jm0.j<MAAssetCache<ms.l>> jVar) {
        this.module = aVar;
        this.assetCacheProvider = jVar;
    }

    public static e a(a aVar, jm0.j<MAAssetCache<ms.l>> jVar) {
        return new e(aVar, jVar);
    }

    public static ModelMapper<ms.u, ks.b> c(a aVar, MAAssetCache<ms.l> mAAssetCache) {
        return (ModelMapper) jm0.i.e(aVar.d(mAAssetCache));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ModelMapper<ms.u, ks.b> get() {
        return c(this.module, (MAAssetCache) this.assetCacheProvider.get());
    }
}
