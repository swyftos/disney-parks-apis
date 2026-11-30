package zu;

import com.disney.wdpro.ma.assets.adapter.MAAssetDocumentChangeListener;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeListener;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class f implements tk0.e<MagicAccessDynamicDataChangeListener<yr.l>> {
    private final tk0.j<MAAssetDocumentChangeListener<yr.l>> documentChangeListenerProvider;
    private final a module;

    private f(a aVar, tk0.j<MAAssetDocumentChangeListener<yr.l>> jVar) {
        this.module = aVar;
        this.documentChangeListenerProvider = jVar;
    }

    public static f a(a aVar, tk0.j<MAAssetDocumentChangeListener<yr.l>> jVar) {
        return new f(aVar, jVar);
    }

    public static MagicAccessDynamicDataChangeListener<yr.l> c(a aVar, MAAssetDocumentChangeListener<yr.l> mAAssetDocumentChangeListener) {
        return (MagicAccessDynamicDataChangeListener) tk0.i.e(aVar.f(mAAssetDocumentChangeListener));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MagicAccessDynamicDataChangeListener<yr.l> get() {
        return c(this.module, (MAAssetDocumentChangeListener) this.documentChangeListenerProvider.get());
    }
}
