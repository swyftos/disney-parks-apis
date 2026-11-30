package com.disney.wdpro.hawkeye.domain.guest.mapper;

import com.disney.wdpro.analytics.o;

/* JADX INFO: loaded from: classes33.dex */
public final class j implements jm0.e<i> {
    private final jm0.j<o> crashHelperProvider;

    private j(jm0.j<o> jVar) {
        this.crashHelperProvider = jVar;
    }

    public static j a(jm0.j<o> jVar) {
        return new j(jVar);
    }

    public static i c(o oVar) {
        return new i(oVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        return c((o) this.crashHelperProvider.get());
    }
}
