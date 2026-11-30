package ew;

/* JADX INFO: loaded from: classes32.dex */
public final class x implements tk0.e<com.disney.wdpro.hawkeye.ui.common.d> {
    private final q module;

    private x(q qVar) {
        this.module = qVar;
    }

    public static x a(q qVar) {
        return new x(qVar);
    }

    public static com.disney.wdpro.hawkeye.ui.common.d c(q qVar) {
        return (com.disney.wdpro.hawkeye.ui.common.d) tk0.i.e(qVar.g());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.ui.common.d get() {
        return c(this.module);
    }
}
