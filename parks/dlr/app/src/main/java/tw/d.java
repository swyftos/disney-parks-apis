package tw;

import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class d implements tk0.e<ModelMapper<yr.r, wr.b>> {
    private final tk0.j<MAAssetCache<yr.l>> assetCacheProvider;
    private final tk0.j<yq.c> externalDeeplinkCacheProvider;
    private final a module;

    private d(a aVar, tk0.j<MAAssetCache<yr.l>> jVar, tk0.j<yq.c> jVar2) {
        this.module = aVar;
        this.assetCacheProvider = jVar;
        this.externalDeeplinkCacheProvider = jVar2;
    }

    public static d a(a aVar, tk0.j<MAAssetCache<yr.l>> jVar, tk0.j<yq.c> jVar2) {
        return new d(aVar, jVar, jVar2);
    }

    public static ModelMapper<yr.r, wr.b> c(a aVar, MAAssetCache<yr.l> mAAssetCache, yq.c cVar) {
        return (ModelMapper) tk0.i.e(aVar.c(mAAssetCache, cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ModelMapper<yr.r, wr.b> get() {
        return c(this.module, (MAAssetCache) this.assetCacheProvider.get(), (yq.c) this.externalDeeplinkCacheProvider.get());
    }
}
