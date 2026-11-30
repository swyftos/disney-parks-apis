package com.disney.wdpro.support.bottombar;

import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.dash.dao.j;
import com.disney.wdpro.facility.dto.DashboardDTO;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class m implements e<j<DashboardDTO>> {
    private final i module;
    private final tk0.j<w> publicDBProvider;

    private m(i iVar, tk0.j<w> jVar) {
        this.module = iVar;
        this.publicDBProvider = jVar;
    }

    public static m a(i iVar, tk0.j<w> jVar) {
        return new m(iVar, jVar);
    }

    public static j<DashboardDTO> c(i iVar, w wVar) {
        return (j) i.e(iVar.e(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public j<DashboardDTO> get() {
        return c(this.module, (w) this.publicDBProvider.get());
    }
}
