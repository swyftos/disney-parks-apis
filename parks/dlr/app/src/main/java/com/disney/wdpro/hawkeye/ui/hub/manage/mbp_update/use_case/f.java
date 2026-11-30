package com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case;

import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class f implements tk0.e<e> {
    private final j<os.d> otaUpdateReporterProvider;

    private f(j<os.d> jVar) {
        this.otaUpdateReporterProvider = jVar;
    }

    public static f a(j<os.d> jVar) {
        return new f(jVar);
    }

    public static e c(os.d dVar) {
        return new e(dVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c((os.d) this.otaUpdateReporterProvider.get());
    }
}
