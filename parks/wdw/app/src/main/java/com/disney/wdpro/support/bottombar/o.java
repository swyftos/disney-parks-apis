package com.disney.wdpro.support.bottombar;

import com.disney.wdpro.dash.dao.i;
import com.disney.wdpro.dash.dao.l;
import com.disney.wdpro.dash.dao.x0;
import com.disney.wdpro.facility.dto.DashboardDTO;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes22.dex */
public final class o implements e<x0> {
    private final i module;
    private final j<i<DashboardDTO>> privateDaoProvider;
    private final j<com.disney.wdpro.dash.dao.j<DashboardDTO>> publicDaoProvider;
    private final j<l<DashboardDTO>> semiPrivateDaoProvider;

    private o(i iVar, j<com.disney.wdpro.dash.dao.j<DashboardDTO>> jVar, j<l<DashboardDTO>> jVar2, j<i<DashboardDTO>> jVar3) {
        this.module = iVar;
        this.publicDaoProvider = jVar;
        this.semiPrivateDaoProvider = jVar2;
        this.privateDaoProvider = jVar3;
    }

    public static o a(i iVar, j<com.disney.wdpro.dash.dao.j<DashboardDTO>> jVar, j<l<DashboardDTO>> jVar2, j<i<DashboardDTO>> jVar3) {
        return new o(iVar, jVar, jVar2, jVar3);
    }

    public static x0 c(i iVar, com.disney.wdpro.dash.dao.j<DashboardDTO> jVar, l<DashboardDTO> lVar, i<DashboardDTO> iVar2) {
        return (x0) jm0.i.e(iVar.g(jVar, lVar, iVar2));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x0 get() {
        return c(this.module, (com.disney.wdpro.dash.dao.j) this.publicDaoProvider.get(), (l) this.semiPrivateDaoProvider.get(), (i) this.privateDaoProvider.get());
    }
}
