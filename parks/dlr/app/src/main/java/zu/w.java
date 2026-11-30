package zu;

import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessLocalizedDynamicDataDAO;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class w implements tk0.e<MagicAccessDynamicData<xq.d>> {
    private final tk0.j<MagicAccessLocalizedDynamicDataDAO<xq.d>> localizedDataProvider;
    private final v module;

    private w(v vVar, tk0.j<MagicAccessLocalizedDynamicDataDAO<xq.d>> jVar) {
        this.module = vVar;
        this.localizedDataProvider = jVar;
    }

    public static w a(v vVar, tk0.j<MagicAccessLocalizedDynamicDataDAO<xq.d>> jVar) {
        return new w(vVar, jVar);
    }

    public static MagicAccessDynamicData<xq.d> c(v vVar, MagicAccessLocalizedDynamicDataDAO<xq.d> magicAccessLocalizedDynamicDataDAO) {
        return (MagicAccessDynamicData) tk0.i.e(vVar.a(magicAccessLocalizedDynamicDataDAO));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MagicAccessDynamicData<xq.d> get() {
        return c(this.module, (MagicAccessLocalizedDynamicDataDAO) this.localizedDataProvider.get());
    }
}
