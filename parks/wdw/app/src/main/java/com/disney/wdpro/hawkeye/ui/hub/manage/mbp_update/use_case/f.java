package com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case;

import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements jm0.e<e> {
    private final j<bt.d> otaUpdateReporterProvider;

    private f(j<bt.d> jVar) {
        this.otaUpdateReporterProvider = jVar;
    }

    public static f a(j<bt.d> jVar) {
        return new f(jVar);
    }

    public static e c(bt.d dVar) {
        return new e(dVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c((bt.d) this.otaUpdateReporterProvider.get());
    }
}
