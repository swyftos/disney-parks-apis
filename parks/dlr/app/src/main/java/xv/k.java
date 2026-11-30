package xv;

import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class k implements tk0.e<MAHeaderHelper> {
    private final d module;

    private k(d dVar) {
        this.module = dVar;
    }

    public static k a(d dVar) {
        return new k(dVar);
    }

    public static MAHeaderHelper c(d dVar) {
        return (MAHeaderHelper) tk0.i.e(dVar.g());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MAHeaderHelper get() {
        return c(this.module);
    }
}
