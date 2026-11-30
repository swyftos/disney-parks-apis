package cw;

import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements jm0.e<ModelMapper<ms.a0, as.b>> {
    private final jm0.j<MAAssetCache<ms.l>> assetCacheProvider;
    private final e module;

    private g(e eVar, jm0.j<MAAssetCache<ms.l>> jVar) {
        this.module = eVar;
        this.assetCacheProvider = jVar;
    }

    public static g a(e eVar, jm0.j<MAAssetCache<ms.l>> jVar) {
        return new g(eVar, jVar);
    }

    public static ModelMapper<ms.a0, as.b> c(e eVar, MAAssetCache<ms.l> mAAssetCache) {
        return (ModelMapper) jm0.i.e(eVar.b(mAAssetCache));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ModelMapper<ms.a0, as.b> get() {
        return c(this.module, (MAAssetCache) this.assetCacheProvider.get());
    }
}
