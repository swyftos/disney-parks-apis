package hv;

import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import tk0.i;
import tk0.j;
import yr.l;
import yr.m;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class e implements tk0.e<ModelMapper<m, cr.a>> {
    private final j<MAAssetCache<l>> assetCacheProvider;
    private final j<yq.c> externalDeeplinkCacheProvider;
    private final b module;

    private e(b bVar, j<MAAssetCache<l>> jVar, j<yq.c> jVar2) {
        this.module = bVar;
        this.assetCacheProvider = jVar;
        this.externalDeeplinkCacheProvider = jVar2;
    }

    public static e a(b bVar, j<MAAssetCache<l>> jVar, j<yq.c> jVar2) {
        return new e(bVar, jVar, jVar2);
    }

    public static ModelMapper<m, cr.a> c(b bVar, MAAssetCache<l> mAAssetCache, yq.c cVar) {
        return (ModelMapper) i.e(bVar.c(mAAssetCache, cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ModelMapper<m, cr.a> get() {
        return c(this.module, (MAAssetCache) this.assetCacheProvider.get(), (yq.c) this.externalDeeplinkCacheProvider.get());
    }
}
