package rw;

import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements jm0.e<ModelMapper<zr.e, zr.b>> {
    private final jm0.j<MAAssetCache<ms.l>> assetCacheProvider;
    private final jm0.j<mr.c> externalDeeplinkCacheProvider;
    private final i module;

    private j(i iVar, jm0.j<MAAssetCache<ms.l>> jVar, jm0.j<mr.c> jVar2) {
        this.module = iVar;
        this.assetCacheProvider = jVar;
        this.externalDeeplinkCacheProvider = jVar2;
    }

    public static j a(i iVar, jm0.j<MAAssetCache<ms.l>> jVar, jm0.j<mr.c> jVar2) {
        return new j(iVar, jVar, jVar2);
    }

    public static ModelMapper<zr.e, zr.b> c(i iVar, MAAssetCache<ms.l> mAAssetCache, mr.c cVar) {
        return (ModelMapper) jm0.i.e(iVar.a(mAAssetCache, cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ModelMapper<zr.e, zr.b> get() {
        return c(this.module, (MAAssetCache) this.assetCacheProvider.get(), (mr.c) this.externalDeeplinkCacheProvider.get());
    }
}
