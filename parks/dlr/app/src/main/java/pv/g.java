package pv;

import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class g implements tk0.e<ModelMapper<yr.a0, mr.b>> {
    private final tk0.j<MAAssetCache<yr.l>> assetCacheProvider;
    private final e module;

    private g(e eVar, tk0.j<MAAssetCache<yr.l>> jVar) {
        this.module = eVar;
        this.assetCacheProvider = jVar;
    }

    public static g a(e eVar, tk0.j<MAAssetCache<yr.l>> jVar) {
        return new g(eVar, jVar);
    }

    public static ModelMapper<yr.a0, mr.b> c(e eVar, MAAssetCache<yr.l> mAAssetCache) {
        return (ModelMapper) tk0.i.e(eVar.b(mAAssetCache));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ModelMapper<yr.a0, mr.b> get() {
        return c(this.module, (MAAssetCache) this.assetCacheProvider.get());
    }
}
