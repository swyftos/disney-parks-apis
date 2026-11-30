package mv;

import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeNotifier;

/* JADX INFO: loaded from: classes37.dex */
public final class o implements jm0.e<MagicAccessDynamicDataChangeNotifier<os.a>> {
    private final n module;

    private o(n nVar) {
        this.module = nVar;
    }

    public static o a(n nVar) {
        return new o(nVar);
    }

    public static MagicAccessDynamicDataChangeNotifier<os.a> c(n nVar) {
        return (MagicAccessDynamicDataChangeNotifier) jm0.i.e(nVar.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MagicAccessDynamicDataChangeNotifier<os.a> get() {
        return c(this.module);
    }
}
