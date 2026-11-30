package my;

import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import jm0.i;
import jm0.j;
import ms.l;
import ms.o;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements jm0.e<ModelMapper<o, tr.c>> {
    private final j<MAAssetCache<l>> assetCacheProvider;
    private final j<mr.c> externalDeeplinkCacheProvider;
    private final a module;

    private c(a aVar, j<MAAssetCache<l>> jVar, j<mr.c> jVar2) {
        this.module = aVar;
        this.assetCacheProvider = jVar;
        this.externalDeeplinkCacheProvider = jVar2;
    }

    public static c a(a aVar, j<MAAssetCache<l>> jVar, j<mr.c> jVar2) {
        return new c(aVar, jVar, jVar2);
    }

    public static ModelMapper<o, tr.c> c(a aVar, MAAssetCache<l> mAAssetCache, mr.c cVar) {
        return (ModelMapper) i.e(aVar.b(mAAssetCache, cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ModelMapper<o, tr.c> get() {
        return c(this.module, (MAAssetCache) this.assetCacheProvider.get(), (mr.c) this.externalDeeplinkCacheProvider.get());
    }
}
