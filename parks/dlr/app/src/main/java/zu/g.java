package zu;

import com.disney.wdpro.ma.assets.adapter.MADefaultAssetDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class g implements tk0.e<MAAssetCache<yr.l>> {
    private final tk0.j<MADefaultAssetDocumentToAssetTypeMapper<yr.l>> assetTypeMapperProvider;
    private final a module;

    private g(a aVar, tk0.j<MADefaultAssetDocumentToAssetTypeMapper<yr.l>> jVar) {
        this.module = aVar;
        this.assetTypeMapperProvider = jVar;
    }

    public static g a(a aVar, tk0.j<MADefaultAssetDocumentToAssetTypeMapper<yr.l>> jVar) {
        return new g(aVar, jVar);
    }

    public static MAAssetCache<yr.l> c(a aVar, MADefaultAssetDocumentToAssetTypeMapper<yr.l> mADefaultAssetDocumentToAssetTypeMapper) {
        return (MAAssetCache) tk0.i.e(aVar.e(mADefaultAssetDocumentToAssetTypeMapper));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MAAssetCache<yr.l> get() {
        return c(this.module, (MADefaultAssetDocumentToAssetTypeMapper) this.assetTypeMapperProvider.get());
    }
}
