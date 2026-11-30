package mv;

import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeListener;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeNotifier;
import java.util.Set;

/* JADX INFO: loaded from: classes37.dex */
public final class q implements jm0.e<MagicAccessDynamicDataChangeNotifier<ms.l>> {
    private final jm0.j<Set<MagicAccessDynamicDataChangeListener<ms.l>>> listenersSetProvider;
    private final n module;

    private q(n nVar, jm0.j<Set<MagicAccessDynamicDataChangeListener<ms.l>>> jVar) {
        this.module = nVar;
        this.listenersSetProvider = jVar;
    }

    public static q a(n nVar, jm0.j<Set<MagicAccessDynamicDataChangeListener<ms.l>>> jVar) {
        return new q(nVar, jVar);
    }

    public static MagicAccessDynamicDataChangeNotifier<ms.l> c(n nVar, Set<MagicAccessDynamicDataChangeListener<ms.l>> set) {
        return (MagicAccessDynamicDataChangeNotifier) jm0.i.e(nVar.c(set));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MagicAccessDynamicDataChangeNotifier<ms.l> get() {
        return c(this.module, (Set) this.listenersSetProvider.get());
    }
}
