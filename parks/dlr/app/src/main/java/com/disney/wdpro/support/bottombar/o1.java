package com.disney.wdpro.support.bottombar;

import com.disney.wdpro.park.dashboard.utils.d;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class o1 implements e<d> {
    private final n1 module;
    private final j<com.disney.wdpro.park.dashboard.utils.e> themeableHeaderNewRelicHelperProvider;

    private o1(n1 n1Var, j<com.disney.wdpro.park.dashboard.utils.e> jVar) {
        this.module = n1Var;
        this.themeableHeaderNewRelicHelperProvider = jVar;
    }

    public static o1 a(n1 n1Var, j<com.disney.wdpro.park.dashboard.utils.e> jVar) {
        return new o1(n1Var, jVar);
    }

    public static d c(n1 n1Var, com.disney.wdpro.park.dashboard.utils.e eVar) {
        return (d) i.e(n1Var.b(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        return c(this.module, (com.disney.wdpro.park.dashboard.utils.e) this.themeableHeaderNewRelicHelperProvider.get());
    }
}
