package zu;

import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeNotifier;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class k implements tk0.e<MagicAccessDynamicDataChangeNotifier<xq.d>> {
    private final i module;

    private k(i iVar) {
        this.module = iVar;
    }

    public static k a(i iVar) {
        return new k(iVar);
    }

    public static MagicAccessDynamicDataChangeNotifier<xq.d> c(i iVar) {
        return (MagicAccessDynamicDataChangeNotifier) tk0.i.e(iVar.b());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MagicAccessDynamicDataChangeNotifier<xq.d> get() {
        return c(this.module);
    }
}
