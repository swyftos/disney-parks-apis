package mw;

import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class n implements tk0.e<MAHeaderHelper> {
    private final j module;

    private n(j jVar) {
        this.module = jVar;
    }

    public static n a(j jVar) {
        return new n(jVar);
    }

    public static MAHeaderHelper c(j jVar) {
        return (MAHeaderHelper) tk0.i.e(jVar.d());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MAHeaderHelper get() {
        return c(this.module);
    }
}
