package lu;

import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class g implements tk0.e<com.disney.wdpro.hawkeye.ui.common.c> {
    private final e module;

    private g(e eVar) {
        this.module = eVar;
    }

    public static g a(e eVar) {
        return new g(eVar);
    }

    public static com.disney.wdpro.hawkeye.ui.common.c c(e eVar) {
        return (com.disney.wdpro.hawkeye.ui.common.c) i.e(eVar.b());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.ui.common.c get() {
        return c(this.module);
    }
}
