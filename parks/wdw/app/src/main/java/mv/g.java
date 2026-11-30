package mv;

import com.disney.wdpro.ma.assets.adapter.MADefaultAssetDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;

/* JADX INFO: loaded from: classes37.dex */
public final class g implements jm0.e<MAAssetCache<ms.l>> {
    private final jm0.j<MADefaultAssetDocumentToAssetTypeMapper<ms.l>> assetTypeMapperProvider;
    private final a module;

    private g(a aVar, jm0.j<MADefaultAssetDocumentToAssetTypeMapper<ms.l>> jVar) {
        this.module = aVar;
        this.assetTypeMapperProvider = jVar;
    }

    public static g a(a aVar, jm0.j<MADefaultAssetDocumentToAssetTypeMapper<ms.l>> jVar) {
        return new g(aVar, jVar);
    }

    public static MAAssetCache<ms.l> c(a aVar, MADefaultAssetDocumentToAssetTypeMapper<ms.l> mADefaultAssetDocumentToAssetTypeMapper) {
        return (MAAssetCache) jm0.i.e(aVar.e(mADefaultAssetDocumentToAssetTypeMapper));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MAAssetCache<ms.l> get() {
        return c(this.module, (MADefaultAssetDocumentToAssetTypeMapper) this.assetTypeMapperProvider.get());
    }
}
