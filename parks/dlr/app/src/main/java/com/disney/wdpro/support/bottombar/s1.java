package com.disney.wdpro.support.bottombar;

import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.dash.dao.l;
import com.disney.wdpro.facility.dto.ThemeableHeaderDataDTO;
import com.disney.wdpro.park.analytics.i;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class s1 implements e<l<ThemeableHeaderDataDTO>> {
    private final j<i> appInstanceIdProvider;
    private final n1 module;
    private final j<w> publicDBProvider;
    private final j<w> semiPrivateDBProvider;

    private s1(n1 n1Var, j<w> jVar, j<w> jVar2, j<i> jVar3) {
        this.module = n1Var;
        this.publicDBProvider = jVar;
        this.semiPrivateDBProvider = jVar2;
        this.appInstanceIdProvider = jVar3;
    }

    public static s1 a(n1 n1Var, j<w> jVar, j<w> jVar2, j<i> jVar3) {
        return new s1(n1Var, jVar, jVar2, jVar3);
    }

    public static l<ThemeableHeaderDataDTO> c(n1 n1Var, w wVar, w wVar2, i iVar) {
        return (l) tk0.i.e(n1Var.f(wVar, wVar2, iVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public l<ThemeableHeaderDataDTO> get() {
        return c(this.module, (w) this.publicDBProvider.get(), (w) this.semiPrivateDBProvider.get(), (i) this.appInstanceIdProvider.get());
    }
}
