package mx;

import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class b implements tk0.e<ModelMapper<yr.m, cr.a>> {
    private final tk0.j<MAAssetCache<yr.l>> assetCacheProvider;
    private final tk0.j<yq.c> externalDeeplinkCacheProvider;
    private final a module;

    private b(a aVar, tk0.j<MAAssetCache<yr.l>> jVar, tk0.j<yq.c> jVar2) {
        this.module = aVar;
        this.assetCacheProvider = jVar;
        this.externalDeeplinkCacheProvider = jVar2;
    }

    public static b a(a aVar, tk0.j<MAAssetCache<yr.l>> jVar, tk0.j<yq.c> jVar2) {
        return new b(aVar, jVar, jVar2);
    }

    public static ModelMapper<yr.m, cr.a> c(a aVar, MAAssetCache<yr.l> mAAssetCache, yq.c cVar) {
        return (ModelMapper) tk0.i.e(aVar.a(mAAssetCache, cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ModelMapper<yr.m, cr.a> get() {
        return c(this.module, (MAAssetCache) this.assetCacheProvider.get(), (yq.c) this.externalDeeplinkCacheProvider.get());
    }
}
