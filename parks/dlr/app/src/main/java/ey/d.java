package ey;

import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;

/* JADX INFO: loaded from: classes32.dex */
public final class d implements tk0.e<ModelMapper<yr.a, zr.a>> {
    private final tk0.j<MAAssetCache<yr.l>> assetCacheProvider;
    private final b module;

    private d(b bVar, tk0.j<MAAssetCache<yr.l>> jVar) {
        this.module = bVar;
        this.assetCacheProvider = jVar;
    }

    public static d a(b bVar, tk0.j<MAAssetCache<yr.l>> jVar) {
        return new d(bVar, jVar);
    }

    public static ModelMapper<yr.a, zr.a> c(b bVar, MAAssetCache<yr.l> mAAssetCache) {
        return (ModelMapper) tk0.i.e(bVar.b(mAAssetCache));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ModelMapper<yr.a, zr.a> get() {
        return c(this.module, (MAAssetCache) this.assetCacheProvider.get());
    }
}
