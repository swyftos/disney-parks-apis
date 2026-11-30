package pv;

import com.disney.wdpro.ma.coroutines.MADispatchers;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class s implements tk0.e<MADispatchers> {
    private final o module;

    private s(o oVar) {
        this.module = oVar;
    }

    public static s a(o oVar) {
        return new s(oVar);
    }

    public static MADispatchers c(o oVar) {
        return (MADispatchers) tk0.i.e(oVar.d());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MADispatchers get() {
        return c(this.module);
    }
}
