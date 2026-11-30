package vx;

import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class q implements tk0.e<MAHeaderHelper> {
    private final k module;

    private q(k kVar) {
        this.module = kVar;
    }

    public static q a(k kVar) {
        return new q(kVar);
    }

    public static MAHeaderHelper c(k kVar) {
        return (MAHeaderHelper) tk0.i.e(kVar.f());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MAHeaderHelper get() {
        return c(this.module);
    }
}
