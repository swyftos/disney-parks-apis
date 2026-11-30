package mv;

import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessLocalizedDynamicDataDAO;

/* JADX INFO: loaded from: classes37.dex */
public final class y implements jm0.e<MagicAccessDynamicData<ms.l>> {
    private final jm0.j<MagicAccessLocalizedDynamicDataDAO<ms.l>> localizedDataProvider;
    private final x module;

    private y(x xVar, jm0.j<MagicAccessLocalizedDynamicDataDAO<ms.l>> jVar) {
        this.module = xVar;
        this.localizedDataProvider = jVar;
    }

    public static y a(x xVar, jm0.j<MagicAccessLocalizedDynamicDataDAO<ms.l>> jVar) {
        return new y(xVar, jVar);
    }

    public static MagicAccessDynamicData<ms.l> c(x xVar, MagicAccessLocalizedDynamicDataDAO<ms.l> magicAccessLocalizedDynamicDataDAO) {
        return (MagicAccessDynamicData) jm0.i.e(xVar.a(magicAccessLocalizedDynamicDataDAO));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MagicAccessDynamicData<ms.l> get() {
        return c(this.module, (MagicAccessLocalizedDynamicDataDAO) this.localizedDataProvider.get());
    }
}
