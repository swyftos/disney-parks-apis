package mv;

import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeNotifier;

/* JADX INFO: loaded from: classes37.dex */
public final class k implements jm0.e<MagicAccessDynamicDataChangeNotifier<lr.d>> {
    private final i module;

    private k(i iVar) {
        this.module = iVar;
    }

    public static k a(i iVar) {
        return new k(iVar);
    }

    public static MagicAccessDynamicDataChangeNotifier<lr.d> c(i iVar) {
        return (MagicAccessDynamicDataChangeNotifier) jm0.i.e(iVar.b());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MagicAccessDynamicDataChangeNotifier<lr.d> get() {
        return c(this.module);
    }
}
