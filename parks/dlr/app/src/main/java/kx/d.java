package kx;

import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import tk0.i;
import tk0.j;
import yr.l;
import yr.y;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class d implements tk0.e<ModelMapper<y, xr.b>> {
    private final j<MAAssetCache<l>> assetCacheProvider;
    private final a module;

    private d(a aVar, j<MAAssetCache<l>> jVar) {
        this.module = aVar;
        this.assetCacheProvider = jVar;
    }

    public static d a(a aVar, j<MAAssetCache<l>> jVar) {
        return new d(aVar, jVar);
    }

    public static ModelMapper<y, xr.b> c(a aVar, MAAssetCache<l> mAAssetCache) {
        return (ModelMapper) i.e(aVar.c(mAAssetCache));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ModelMapper<y, xr.b> get() {
        return c(this.module, (MAAssetCache) this.assetCacheProvider.get());
    }
}
