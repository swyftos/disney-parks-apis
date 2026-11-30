package zu;

import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class l implements tk0.e<tq.b<xq.a>> {
    private final tk0.j<MagicAccessDynamicData<xq.d>> configurationDAOProvider;
    private final i module;

    private l(i iVar, tk0.j<MagicAccessDynamicData<xq.d>> jVar) {
        this.module = iVar;
        this.configurationDAOProvider = jVar;
    }

    public static l a(i iVar, tk0.j<MagicAccessDynamicData<xq.d>> jVar) {
        return new l(iVar, jVar);
    }

    public static tq.b<xq.a> c(i iVar, MagicAccessDynamicData<xq.d> magicAccessDynamicData) {
        return (tq.b) tk0.i.e(iVar.c(magicAccessDynamicData));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public tq.b<xq.a> get() {
        return c(this.module, (MagicAccessDynamicData) this.configurationDAOProvider.get());
    }
}
