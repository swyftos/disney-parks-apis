package uv;

import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import jm0.i;
import jm0.j;
import ms.l;
import ms.m;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements jm0.e<ModelMapper<m, qr.a>> {
    private final j<MAAssetCache<l>> assetCacheProvider;
    private final j<mr.c> externalDeeplinkCacheProvider;
    private final b module;

    private e(b bVar, j<MAAssetCache<l>> jVar, j<mr.c> jVar2) {
        this.module = bVar;
        this.assetCacheProvider = jVar;
        this.externalDeeplinkCacheProvider = jVar2;
    }

    public static e a(b bVar, j<MAAssetCache<l>> jVar, j<mr.c> jVar2) {
        return new e(bVar, jVar, jVar2);
    }

    public static ModelMapper<m, qr.a> c(b bVar, MAAssetCache<l> mAAssetCache, mr.c cVar) {
        return (ModelMapper) i.e(bVar.c(mAAssetCache, cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ModelMapper<m, qr.a> get() {
        return c(this.module, (MAAssetCache) this.assetCacheProvider.get(), (mr.c) this.externalDeeplinkCacheProvider.get());
    }
}
