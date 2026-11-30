package mv;

import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeListener;

/* JADX INFO: loaded from: classes37.dex */
public final class h implements jm0.e<MagicAccessDynamicDataChangeListener<ms.l>> {
    private final jm0.j<nr.a<ms.l>> documentChangeListenerProvider;
    private final a module;

    private h(a aVar, jm0.j<nr.a<ms.l>> jVar) {
        this.module = aVar;
        this.documentChangeListenerProvider = jVar;
    }

    public static h a(a aVar, jm0.j<nr.a<ms.l>> jVar) {
        return new h(aVar, jVar);
    }

    public static MagicAccessDynamicDataChangeListener<ms.l> c(a aVar, nr.a<ms.l> aVar2) {
        return (MagicAccessDynamicDataChangeListener) jm0.i.e(aVar.g(aVar2));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MagicAccessDynamicDataChangeListener<ms.l> get() {
        return c(this.module, (nr.a) this.documentChangeListenerProvider.get());
    }
}
