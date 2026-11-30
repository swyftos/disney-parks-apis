package mw;

import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class c implements tk0.e<ModelMapper<lr.e, lr.b>> {
    private final tk0.j<MAAssetCache<yr.l>> assetCacheProvider;
    private final tk0.j<yq.c> externalDeeplinkCacheProvider;
    private final b module;

    private c(b bVar, tk0.j<MAAssetCache<yr.l>> jVar, tk0.j<yq.c> jVar2) {
        this.module = bVar;
        this.assetCacheProvider = jVar;
        this.externalDeeplinkCacheProvider = jVar2;
    }

    public static c a(b bVar, tk0.j<MAAssetCache<yr.l>> jVar, tk0.j<yq.c> jVar2) {
        return new c(bVar, jVar, jVar2);
    }

    public static ModelMapper<lr.e, lr.b> c(b bVar, MAAssetCache<yr.l> mAAssetCache, yq.c cVar) {
        return (ModelMapper) tk0.i.e(bVar.a(mAAssetCache, cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ModelMapper<lr.e, lr.b> get() {
        return c(this.module, (MAAssetCache) this.assetCacheProvider.get(), (yq.c) this.externalDeeplinkCacheProvider.get());
    }
}
