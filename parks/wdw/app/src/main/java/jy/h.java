package jy;

import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements jm0.e<ModelMapper<ms.j, sr.a>> {
    private final jm0.j<MAAssetCache<ms.l>> assetCacheProvider;
    private final jm0.j<mr.c> deeplinkCacheProvider;
    private final jm0.j<jr.a> iconMapperProvider;
    private final g module;

    private h(g gVar, jm0.j<MAAssetCache<ms.l>> jVar, jm0.j<jr.a> jVar2, jm0.j<mr.c> jVar3) {
        this.module = gVar;
        this.assetCacheProvider = jVar;
        this.iconMapperProvider = jVar2;
        this.deeplinkCacheProvider = jVar3;
    }

    public static h a(g gVar, jm0.j<MAAssetCache<ms.l>> jVar, jm0.j<jr.a> jVar2, jm0.j<mr.c> jVar3) {
        return new h(gVar, jVar, jVar2, jVar3);
    }

    public static ModelMapper<ms.j, sr.a> c(g gVar, MAAssetCache<ms.l> mAAssetCache, jr.a aVar, mr.c cVar) {
        return (ModelMapper) jm0.i.e(gVar.a(mAAssetCache, aVar, cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ModelMapper<ms.j, sr.a> get() {
        return c(this.module, (MAAssetCache) this.assetCacheProvider.get(), (jr.a) this.iconMapperProvider.get(), (mr.c) this.deeplinkCacheProvider.get());
    }
}
