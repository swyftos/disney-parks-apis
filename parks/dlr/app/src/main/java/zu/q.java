package zu;

import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeListener;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeNotifier;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class q implements tk0.e<MagicAccessDynamicDataChangeNotifier<yr.l>> {
    private final tk0.j<Set<MagicAccessDynamicDataChangeListener<yr.l>>> listenersSetProvider;
    private final n module;

    private q(n nVar, tk0.j<Set<MagicAccessDynamicDataChangeListener<yr.l>>> jVar) {
        this.module = nVar;
        this.listenersSetProvider = jVar;
    }

    public static q a(n nVar, tk0.j<Set<MagicAccessDynamicDataChangeListener<yr.l>>> jVar) {
        return new q(nVar, jVar);
    }

    public static MagicAccessDynamicDataChangeNotifier<yr.l> c(n nVar, Set<MagicAccessDynamicDataChangeListener<yr.l>> set) {
        return (MagicAccessDynamicDataChangeNotifier) tk0.i.e(nVar.c(set));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MagicAccessDynamicDataChangeNotifier<yr.l> get() {
        return c(this.module, (Set) this.listenersSetProvider.get());
    }
}
