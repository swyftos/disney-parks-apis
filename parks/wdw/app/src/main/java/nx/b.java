package nx;

import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import ms.l;
import ms.w;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements jm0.e<ModelMapper<w, hs.a>> {
    private final jm0.j<MAAssetCache<l>> assetCacheProvider;
    private final a module;

    private b(a aVar, jm0.j<MAAssetCache<l>> jVar) {
        this.module = aVar;
        this.assetCacheProvider = jVar;
    }

    public static b a(a aVar, jm0.j<MAAssetCache<l>> jVar) {
        return new b(aVar, jVar);
    }

    public static ModelMapper<w, hs.a> c(a aVar, MAAssetCache<l> mAAssetCache) {
        return (ModelMapper) jm0.i.e(aVar.a(mAAssetCache));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ModelMapper<w, hs.a> get() {
        return c(this.module, (MAAssetCache) this.assetCacheProvider.get());
    }
}
