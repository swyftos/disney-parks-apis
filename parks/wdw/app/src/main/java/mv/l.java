package mv;

import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;

/* JADX INFO: loaded from: classes37.dex */
public final class l implements jm0.e<hr.b<lr.a>> {
    private final jm0.j<MagicAccessDynamicData<lr.d>> configurationDAOProvider;
    private final i module;

    private l(i iVar, jm0.j<MagicAccessDynamicData<lr.d>> jVar) {
        this.module = iVar;
        this.configurationDAOProvider = jVar;
    }

    public static l a(i iVar, jm0.j<MagicAccessDynamicData<lr.d>> jVar) {
        return new l(iVar, jVar);
    }

    public static hr.b<lr.a> c(i iVar, MagicAccessDynamicData<lr.d> magicAccessDynamicData) {
        return (hr.b) jm0.i.e(iVar.c(magicAccessDynamicData));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public hr.b<lr.a> get() {
        return c(this.module, (MagicAccessDynamicData) this.configurationDAOProvider.get());
    }
}
