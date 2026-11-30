package com.disney.wdpro.support.bottombar;

import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.dash.dao.l;
import com.disney.wdpro.facility.dto.DashboardDTO;
import com.disney.wdpro.park.analytics.i;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes22.dex */
public final class n implements e<l<DashboardDTO>> {
    private final j<i> appInstanceIdProvider;
    private final i module;
    private final j<w> publicDBProvider;
    private final j<w> semiPrivateDBProvider;

    private n(i iVar, j<w> jVar, j<w> jVar2, j<i> jVar3) {
        this.module = iVar;
        this.publicDBProvider = jVar;
        this.semiPrivateDBProvider = jVar2;
        this.appInstanceIdProvider = jVar3;
    }

    public static n a(i iVar, j<w> jVar, j<w> jVar2, j<i> jVar3) {
        return new n(iVar, jVar, jVar2, jVar3);
    }

    public static l<DashboardDTO> c(i iVar, w wVar, w wVar2, i iVar2) {
        return (l) jm0.i.e(iVar.f(wVar, wVar2, iVar2));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public l<DashboardDTO> get() {
        return c(this.module, (w) this.publicDBProvider.get(), (w) this.semiPrivateDBProvider.get(), (i) this.appInstanceIdProvider.get());
    }
}
