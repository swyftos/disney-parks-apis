package mv;

import com.disney.wdpro.ma.assets.adapter.MAAssetDocumentChangeListener;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeListener;

/* JADX INFO: loaded from: classes37.dex */
public final class f implements jm0.e<MagicAccessDynamicDataChangeListener<ms.l>> {
    private final jm0.j<MAAssetDocumentChangeListener<ms.l>> documentChangeListenerProvider;
    private final a module;

    private f(a aVar, jm0.j<MAAssetDocumentChangeListener<ms.l>> jVar) {
        this.module = aVar;
        this.documentChangeListenerProvider = jVar;
    }

    public static f a(a aVar, jm0.j<MAAssetDocumentChangeListener<ms.l>> jVar) {
        return new f(aVar, jVar);
    }

    public static MagicAccessDynamicDataChangeListener<ms.l> c(a aVar, MAAssetDocumentChangeListener<ms.l> mAAssetDocumentChangeListener) {
        return (MagicAccessDynamicDataChangeListener) jm0.i.e(aVar.f(mAAssetDocumentChangeListener));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MagicAccessDynamicDataChangeListener<ms.l> get() {
        return c(this.module, (MAAssetDocumentChangeListener) this.documentChangeListenerProvider.get());
    }
}
