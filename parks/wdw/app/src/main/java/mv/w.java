package mv;

import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessLocalizedDynamicDataDAO;

/* JADX INFO: loaded from: classes37.dex */
public final class w implements jm0.e<MagicAccessDynamicData<lr.d>> {
    private final jm0.j<MagicAccessLocalizedDynamicDataDAO<lr.d>> localizedDataProvider;
    private final v module;

    private w(v vVar, jm0.j<MagicAccessLocalizedDynamicDataDAO<lr.d>> jVar) {
        this.module = vVar;
        this.localizedDataProvider = jVar;
    }

    public static w a(v vVar, jm0.j<MagicAccessLocalizedDynamicDataDAO<lr.d>> jVar) {
        return new w(vVar, jVar);
    }

    public static MagicAccessDynamicData<lr.d> c(v vVar, MagicAccessLocalizedDynamicDataDAO<lr.d> magicAccessLocalizedDynamicDataDAO) {
        return (MagicAccessDynamicData) jm0.i.e(vVar.a(magicAccessLocalizedDynamicDataDAO));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MagicAccessDynamicData<lr.d> get() {
        return c(this.module, (MagicAccessLocalizedDynamicDataDAO) this.localizedDataProvider.get());
    }
}
