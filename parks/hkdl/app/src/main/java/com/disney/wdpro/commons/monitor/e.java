package com.disney.wdpro.commons.monitor;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class e implements dl0.e<d> {
    private final dl0.j<qm.j> analyticsHelperProvider;

    private e(dl0.j<qm.j> jVar) {
        this.analyticsHelperProvider = jVar;
    }

    public static e a(dl0.j<qm.j> jVar) {
        return new e(jVar);
    }

    public static d c(qm.j jVar) {
        return new d(jVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        return c((qm.j) this.analyticsHelperProvider.get());
    }
}
