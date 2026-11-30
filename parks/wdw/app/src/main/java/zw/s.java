package zw;

/* JADX INFO: loaded from: classes3.dex */
public final class s implements jm0.e<com.disney.wdpro.hawkeye.ui.common.d> {
    private final j module;

    private s(j jVar) {
        this.module = jVar;
    }

    public static s a(j jVar) {
        return new s(jVar);
    }

    public static com.disney.wdpro.hawkeye.ui.common.d c(j jVar) {
        return (com.disney.wdpro.hawkeye.ui.common.d) jm0.i.e(jVar.i());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.ui.common.d get() {
        return c(this.module);
    }
}
