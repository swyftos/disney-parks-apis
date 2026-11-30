package vx;

import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class h implements tk0.e<ModelMapper<yr.j, er.a>> {
    private final tk0.j<MAAssetCache<yr.l>> assetCacheProvider;
    private final tk0.j<yq.c> deeplinkCacheProvider;
    private final tk0.j<vq.a> iconMapperProvider;
    private final g module;

    private h(g gVar, tk0.j<MAAssetCache<yr.l>> jVar, tk0.j<vq.a> jVar2, tk0.j<yq.c> jVar3) {
        this.module = gVar;
        this.assetCacheProvider = jVar;
        this.iconMapperProvider = jVar2;
        this.deeplinkCacheProvider = jVar3;
    }

    public static h a(g gVar, tk0.j<MAAssetCache<yr.l>> jVar, tk0.j<vq.a> jVar2, tk0.j<yq.c> jVar3) {
        return new h(gVar, jVar, jVar2, jVar3);
    }

    public static ModelMapper<yr.j, er.a> c(g gVar, MAAssetCache<yr.l> mAAssetCache, vq.a aVar, yq.c cVar) {
        return (ModelMapper) tk0.i.e(gVar.a(mAAssetCache, aVar, cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ModelMapper<yr.j, er.a> get() {
        return c(this.module, (MAAssetCache) this.assetCacheProvider.get(), (vq.a) this.iconMapperProvider.get(), (yq.c) this.deeplinkCacheProvider.get());
    }
}
