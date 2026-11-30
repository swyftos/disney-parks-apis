package com.disney.wdpro.support.bottombar;

import r30.SessionSyncFiltersConfig;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class l1 implements e<c1.b> {
    private final j<SessionSyncFiltersConfig> configProvider;
    private final c1 module;

    private l1(c1 c1Var, j<SessionSyncFiltersConfig> jVar) {
        this.module = c1Var;
        this.configProvider = jVar;
    }

    public static l1 a(c1 c1Var, j<SessionSyncFiltersConfig> jVar) {
        return new l1(c1Var, jVar);
    }

    public static c1.b c(c1 c1Var, SessionSyncFiltersConfig sessionSyncFiltersConfig) {
        return (c1.b) i.e(c1Var.f(sessionSyncFiltersConfig));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c1.b get() {
        return c(this.module, (SessionSyncFiltersConfig) this.configProvider.get());
    }
}
