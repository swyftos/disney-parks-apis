package tw;

import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class e implements tk0.e<ModelMapper<yr.u, wr.b>> {
    private final tk0.j<MAAssetCache<yr.l>> assetCacheProvider;
    private final a module;

    private e(a aVar, tk0.j<MAAssetCache<yr.l>> jVar) {
        this.module = aVar;
        this.assetCacheProvider = jVar;
    }

    public static e a(a aVar, tk0.j<MAAssetCache<yr.l>> jVar) {
        return new e(aVar, jVar);
    }

    public static ModelMapper<yr.u, wr.b> c(a aVar, MAAssetCache<yr.l> mAAssetCache) {
        return (ModelMapper) tk0.i.e(aVar.d(mAAssetCache));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ModelMapper<yr.u, wr.b> get() {
        return c(this.module, (MAAssetCache) this.assetCacheProvider.get());
    }
}
