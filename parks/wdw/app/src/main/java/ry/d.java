package ry;

import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements jm0.e<ModelMapper<ms.a, ns.a>> {
    private final jm0.j<MAAssetCache<ms.l>> assetCacheProvider;
    private final b module;

    private d(b bVar, jm0.j<MAAssetCache<ms.l>> jVar) {
        this.module = bVar;
        this.assetCacheProvider = jVar;
    }

    public static d a(b bVar, jm0.j<MAAssetCache<ms.l>> jVar) {
        return new d(bVar, jVar);
    }

    public static ModelMapper<ms.a, ns.a> c(b bVar, MAAssetCache<ms.l> mAAssetCache) {
        return (ModelMapper) jm0.i.e(bVar.b(mAAssetCache));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ModelMapper<ms.a, ns.a> get() {
        return c(this.module, (MAAssetCache) this.assetCacheProvider.get());
    }
}
