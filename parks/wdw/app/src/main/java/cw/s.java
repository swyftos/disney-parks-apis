package cw;

import com.disney.wdpro.ma.coroutines.MADispatchers;

/* JADX INFO: loaded from: classes3.dex */
public final class s implements jm0.e<MADispatchers> {
    private final o module;

    private s(o oVar) {
        this.module = oVar;
    }

    public static s a(o oVar) {
        return new s(oVar);
    }

    public static MADispatchers c(o oVar) {
        return (MADispatchers) jm0.i.e(oVar.d());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MADispatchers get() {
        return c(this.module);
    }
}
