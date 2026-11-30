package zx;

import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements jm0.e<ModelMapper<ms.m, qr.a>> {
    private final jm0.j<MAAssetCache<ms.l>> assetCacheProvider;
    private final jm0.j<mr.c> externalDeeplinkCacheProvider;
    private final a module;

    private b(a aVar, jm0.j<MAAssetCache<ms.l>> jVar, jm0.j<mr.c> jVar2) {
        this.module = aVar;
        this.assetCacheProvider = jVar;
        this.externalDeeplinkCacheProvider = jVar2;
    }

    public static b a(a aVar, jm0.j<MAAssetCache<ms.l>> jVar, jm0.j<mr.c> jVar2) {
        return new b(aVar, jVar, jVar2);
    }

    public static ModelMapper<ms.m, qr.a> c(a aVar, MAAssetCache<ms.l> mAAssetCache, mr.c cVar) {
        return (ModelMapper) jm0.i.e(aVar.a(mAAssetCache, cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ModelMapper<ms.m, qr.a> get() {
        return c(this.module, (MAAssetCache) this.assetCacheProvider.get(), (mr.c) this.externalDeeplinkCacheProvider.get());
    }
}
