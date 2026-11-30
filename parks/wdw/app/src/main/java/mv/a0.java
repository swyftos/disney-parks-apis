package mv;

import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessLocalizedDynamicDataDAO;

/* JADX INFO: loaded from: classes37.dex */
public final class a0 implements jm0.e<MagicAccessDynamicData<os.a>> {
    private final jm0.j<MagicAccessLocalizedDynamicDataDAO<os.a>> localizedDataProvider;
    private final z module;

    private a0(z zVar, jm0.j<MagicAccessLocalizedDynamicDataDAO<os.a>> jVar) {
        this.module = zVar;
        this.localizedDataProvider = jVar;
    }

    public static a0 a(z zVar, jm0.j<MagicAccessLocalizedDynamicDataDAO<os.a>> jVar) {
        return new a0(zVar, jVar);
    }

    public static MagicAccessDynamicData<os.a> c(z zVar, MagicAccessLocalizedDynamicDataDAO<os.a> magicAccessLocalizedDynamicDataDAO) {
        return (MagicAccessDynamicData) jm0.i.e(zVar.a(magicAccessLocalizedDynamicDataDAO));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MagicAccessDynamicData<os.a> get() {
        return c(this.module, (MagicAccessLocalizedDynamicDataDAO) this.localizedDataProvider.get());
    }
}
