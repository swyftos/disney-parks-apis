package ew;

import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;

/* JADX INFO: loaded from: classes32.dex */
public final class j implements tk0.e<ModelMapper<lr.e, lr.b>> {
    private final tk0.j<MAAssetCache<yr.l>> assetCacheProvider;
    private final tk0.j<yq.c> externalDeeplinkCacheProvider;
    private final i module;

    private j(i iVar, tk0.j<MAAssetCache<yr.l>> jVar, tk0.j<yq.c> jVar2) {
        this.module = iVar;
        this.assetCacheProvider = jVar;
        this.externalDeeplinkCacheProvider = jVar2;
    }

    public static j a(i iVar, tk0.j<MAAssetCache<yr.l>> jVar, tk0.j<yq.c> jVar2) {
        return new j(iVar, jVar, jVar2);
    }

    public static ModelMapper<lr.e, lr.b> c(i iVar, MAAssetCache<yr.l> mAAssetCache, yq.c cVar) {
        return (ModelMapper) tk0.i.e(iVar.a(mAAssetCache, cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ModelMapper<lr.e, lr.b> get() {
        return c(this.module, (MAAssetCache) this.assetCacheProvider.get(), (yq.c) this.externalDeeplinkCacheProvider.get());
    }
}
