package zu;

import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeListener;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class h implements tk0.e<MagicAccessDynamicDataChangeListener<yr.l>> {
    private final tk0.j<zq.a<yr.l>> documentChangeListenerProvider;
    private final a module;

    private h(a aVar, tk0.j<zq.a<yr.l>> jVar) {
        this.module = aVar;
        this.documentChangeListenerProvider = jVar;
    }

    public static h a(a aVar, tk0.j<zq.a<yr.l>> jVar) {
        return new h(aVar, jVar);
    }

    public static MagicAccessDynamicDataChangeListener<yr.l> c(a aVar, zq.a<yr.l> aVar2) {
        return (MagicAccessDynamicDataChangeListener) tk0.i.e(aVar.g(aVar2));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MagicAccessDynamicDataChangeListener<yr.l> get() {
        return c(this.module, (zq.a) this.documentChangeListenerProvider.get());
    }
}
