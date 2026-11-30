package gy;

import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements jm0.e<ModelMapper<ms.i, rr.a>> {
    private final jm0.j<MAAssetCache<ms.l>> assetCacheProvider;
    private final jm0.j<mr.c> deeplinkCacheProvider;
    private final g module;

    private h(g gVar, jm0.j<MAAssetCache<ms.l>> jVar, jm0.j<mr.c> jVar2) {
        this.module = gVar;
        this.assetCacheProvider = jVar;
        this.deeplinkCacheProvider = jVar2;
    }

    public static h a(g gVar, jm0.j<MAAssetCache<ms.l>> jVar, jm0.j<mr.c> jVar2) {
        return new h(gVar, jVar, jVar2);
    }

    public static ModelMapper<ms.i, rr.a> c(g gVar, MAAssetCache<ms.l> mAAssetCache, mr.c cVar) {
        return (ModelMapper) jm0.i.e(gVar.a(mAAssetCache, cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ModelMapper<ms.i, rr.a> get() {
        return c(this.module, (MAAssetCache) this.assetCacheProvider.get(), (mr.c) this.deeplinkCacheProvider.get());
    }
}
