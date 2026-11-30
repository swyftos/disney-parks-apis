package yx;

import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import tk0.i;
import tk0.j;
import yr.l;
import yr.o;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class c implements tk0.e<ModelMapper<o, fr.c>> {
    private final j<MAAssetCache<l>> assetCacheProvider;
    private final j<yq.c> externalDeeplinkCacheProvider;
    private final a module;

    private c(a aVar, j<MAAssetCache<l>> jVar, j<yq.c> jVar2) {
        this.module = aVar;
        this.assetCacheProvider = jVar;
        this.externalDeeplinkCacheProvider = jVar2;
    }

    public static c a(a aVar, j<MAAssetCache<l>> jVar, j<yq.c> jVar2) {
        return new c(aVar, jVar, jVar2);
    }

    public static ModelMapper<o, fr.c> c(a aVar, MAAssetCache<l> mAAssetCache, yq.c cVar) {
        return (ModelMapper) i.e(aVar.b(mAAssetCache, cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ModelMapper<o, fr.c> get() {
        return c(this.module, (MAAssetCache) this.assetCacheProvider.get(), (yq.c) this.externalDeeplinkCacheProvider.get());
    }
}
