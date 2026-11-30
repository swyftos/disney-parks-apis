package ax;

import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import yr.l;
import yr.w;

/* JADX INFO: loaded from: classes32.dex */
public final class b implements tk0.e<ModelMapper<w, tr.a>> {
    private final tk0.j<MAAssetCache<l>> assetCacheProvider;
    private final a module;

    private b(a aVar, tk0.j<MAAssetCache<l>> jVar) {
        this.module = aVar;
        this.assetCacheProvider = jVar;
    }

    public static b a(a aVar, tk0.j<MAAssetCache<l>> jVar) {
        return new b(aVar, jVar);
    }

    public static ModelMapper<w, tr.a> c(a aVar, MAAssetCache<l> mAAssetCache) {
        return (ModelMapper) tk0.i.e(aVar.a(mAAssetCache));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ModelMapper<w, tr.a> get() {
        return c(this.module, (MAAssetCache) this.assetCacheProvider.get());
    }
}
