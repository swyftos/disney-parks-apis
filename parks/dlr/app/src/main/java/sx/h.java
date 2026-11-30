package sx;

import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class h implements tk0.e<ModelMapper<yr.i, dr.a>> {
    private final tk0.j<MAAssetCache<yr.l>> assetCacheProvider;
    private final tk0.j<yq.c> deeplinkCacheProvider;
    private final g module;

    private h(g gVar, tk0.j<MAAssetCache<yr.l>> jVar, tk0.j<yq.c> jVar2) {
        this.module = gVar;
        this.assetCacheProvider = jVar;
        this.deeplinkCacheProvider = jVar2;
    }

    public static h a(g gVar, tk0.j<MAAssetCache<yr.l>> jVar, tk0.j<yq.c> jVar2) {
        return new h(gVar, jVar, jVar2);
    }

    public static ModelMapper<yr.i, dr.a> c(g gVar, MAAssetCache<yr.l> mAAssetCache, yq.c cVar) {
        return (ModelMapper) tk0.i.e(gVar.a(mAAssetCache, cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ModelMapper<yr.i, dr.a> get() {
        return c(this.module, (MAAssetCache) this.assetCacheProvider.get(), (yq.c) this.deeplinkCacheProvider.get());
    }
}
