package zu;

import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessLocalizedDynamicDataDAO;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class y implements tk0.e<MagicAccessDynamicData<yr.l>> {
    private final tk0.j<MagicAccessLocalizedDynamicDataDAO<yr.l>> localizedDataProvider;
    private final x module;

    private y(x xVar, tk0.j<MagicAccessLocalizedDynamicDataDAO<yr.l>> jVar) {
        this.module = xVar;
        this.localizedDataProvider = jVar;
    }

    public static y a(x xVar, tk0.j<MagicAccessLocalizedDynamicDataDAO<yr.l>> jVar) {
        return new y(xVar, jVar);
    }

    public static MagicAccessDynamicData<yr.l> c(x xVar, MagicAccessLocalizedDynamicDataDAO<yr.l> magicAccessLocalizedDynamicDataDAO) {
        return (MagicAccessDynamicData) tk0.i.e(xVar.a(magicAccessLocalizedDynamicDataDAO));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MagicAccessDynamicData<yr.l> get() {
        return c(this.module, (MagicAccessLocalizedDynamicDataDAO) this.localizedDataProvider.get());
    }
}
