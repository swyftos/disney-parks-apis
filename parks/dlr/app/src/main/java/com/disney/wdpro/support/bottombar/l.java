package com.disney.wdpro.support.bottombar;

import com.disney.wdpro.dash.couchbase.m;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.dash.dao.i;
import com.disney.wdpro.dash.util.d;
import com.disney.wdpro.facility.dto.DashboardDTO;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class l implements e<i<DashboardDTO>> {
    private final j<d> cbAuthStorageProvider;
    private final j<com.disney.wdpro.dash.dash_secure.e> dashSecureConfigProvider;
    private final j<m> dbManagerProvider;
    private final i module;
    private final j<w> publicDBProvider;

    private l(i iVar, j<w> jVar, j<m> jVar2, j<com.disney.wdpro.dash.dash_secure.e> jVar3, j<d> jVar4) {
        this.module = iVar;
        this.publicDBProvider = jVar;
        this.dbManagerProvider = jVar2;
        this.dashSecureConfigProvider = jVar3;
        this.cbAuthStorageProvider = jVar4;
    }

    public static l a(i iVar, j<w> jVar, j<m> jVar2, j<com.disney.wdpro.dash.dash_secure.e> jVar3, j<d> jVar4) {
        return new l(iVar, jVar, jVar2, jVar3, jVar4);
    }

    public static i<DashboardDTO> c(i iVar, w wVar, m mVar, com.disney.wdpro.dash.dash_secure.e eVar, d dVar) {
        return (i) tk0.i.e(iVar.d(wVar, mVar, eVar, dVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i<DashboardDTO> get() {
        return c(this.module, (w) this.publicDBProvider.get(), (m) this.dbManagerProvider.get(), (com.disney.wdpro.dash.dash_secure.e) this.dashSecureConfigProvider.get(), (d) this.cbAuthStorageProvider.get());
    }
}
