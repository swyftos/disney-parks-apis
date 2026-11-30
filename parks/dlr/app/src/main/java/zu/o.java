package zu;

import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeNotifier;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class o implements tk0.e<MagicAccessDynamicDataChangeNotifier<as.a>> {
    private final n module;

    private o(n nVar) {
        this.module = nVar;
    }

    public static o a(n nVar) {
        return new o(nVar);
    }

    public static MagicAccessDynamicDataChangeNotifier<as.a> c(n nVar) {
        return (MagicAccessDynamicDataChangeNotifier) tk0.i.e(nVar.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MagicAccessDynamicDataChangeNotifier<as.a> get() {
        return c(this.module);
    }
}
