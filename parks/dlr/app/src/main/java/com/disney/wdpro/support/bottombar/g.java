package com.disney.wdpro.support.bottombar;

import com.disney.wdpro.park.dashboard.module.dashsecure.DashSecureSource;
import com.disney.wdpro.support.dashboard.CardSource;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class g implements e<CardSource> {
    private final j<DashSecureSource> dashSecureSourceProvider;
    private final e module;

    private g(e eVar, j<DashSecureSource> jVar) {
        this.module = eVar;
        this.dashSecureSourceProvider = jVar;
    }

    public static g a(e eVar, j<DashSecureSource> jVar) {
        return new g(eVar, jVar);
    }

    public static CardSource c(e eVar, DashSecureSource dashSecureSource) {
        return (CardSource) i.e(eVar.b(dashSecureSource));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CardSource get() {
        return c(this.module, (DashSecureSource) this.dashSecureSourceProvider.get());
    }
}
