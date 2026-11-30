package zu;

import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessLocalizedDynamicDataDAO;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class a0 implements tk0.e<MagicAccessDynamicData<as.a>> {
    private final tk0.j<MagicAccessLocalizedDynamicDataDAO<as.a>> localizedDataProvider;
    private final z module;

    private a0(z zVar, tk0.j<MagicAccessLocalizedDynamicDataDAO<as.a>> jVar) {
        this.module = zVar;
        this.localizedDataProvider = jVar;
    }

    public static a0 a(z zVar, tk0.j<MagicAccessLocalizedDynamicDataDAO<as.a>> jVar) {
        return new a0(zVar, jVar);
    }

    public static MagicAccessDynamicData<as.a> c(z zVar, MagicAccessLocalizedDynamicDataDAO<as.a> magicAccessLocalizedDynamicDataDAO) {
        return (MagicAccessDynamicData) tk0.i.e(zVar.a(magicAccessLocalizedDynamicDataDAO));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MagicAccessDynamicData<as.a> get() {
        return c(this.module, (MagicAccessLocalizedDynamicDataDAO) this.localizedDataProvider.get());
    }
}
