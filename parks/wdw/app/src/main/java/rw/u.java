package rw;

import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;

/* JADX INFO: loaded from: classes3.dex */
public final class u implements jm0.e<MAHeaderHelper> {
    private final q module;

    private u(q qVar) {
        this.module = qVar;
    }

    public static u a(q qVar) {
        return new u(qVar);
    }

    public static MAHeaderHelper c(q qVar) {
        return (MAHeaderHelper) jm0.i.e(qVar.d());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MAHeaderHelper get() {
        return c(this.module);
    }
}
