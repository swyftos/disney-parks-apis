package com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.use_case;

import com.disney.wdpro.analytics.o;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements e<b> {
    private final j<fv.c> connectionReporterProvider;
    private final j<o> crashHelperProvider;
    private final j<com.disney.wdpro.hawkeye.headless.api.c> headlessApiProvider;

    private c(j<com.disney.wdpro.hawkeye.headless.api.c> jVar, j<fv.c> jVar2, j<o> jVar3) {
        this.headlessApiProvider = jVar;
        this.connectionReporterProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static c a(j<com.disney.wdpro.hawkeye.headless.api.c> jVar, j<fv.c> jVar2, j<o> jVar3) {
        return new c(jVar, jVar2, jVar3);
    }

    public static b c(com.disney.wdpro.hawkeye.headless.api.c cVar, fv.c cVar2, o oVar) {
        return new b(cVar, cVar2, oVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((com.disney.wdpro.hawkeye.headless.api.c) this.headlessApiProvider.get(), (fv.c) this.connectionReporterProvider.get(), (o) this.crashHelperProvider.get());
    }
}
