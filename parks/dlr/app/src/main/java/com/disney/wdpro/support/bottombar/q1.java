package com.disney.wdpro.support.bottombar;

import com.disney.wdpro.dash.couchbase.m;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.dash.dao.i;
import com.disney.wdpro.dash.util.d;
import com.disney.wdpro.facility.dto.ThemeableHeaderDataDTO;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class q1 implements e<i<ThemeableHeaderDataDTO>> {
    private final j<d> cbAuthStorageProvider;
    private final j<com.disney.wdpro.dash.dash_secure.e> dashSecureConfigProvider;
    private final j<m> dbManagerProvider;
    private final n1 module;
    private final j<w> publicDBProvider;

    private q1(n1 n1Var, j<w> jVar, j<m> jVar2, j<com.disney.wdpro.dash.dash_secure.e> jVar3, j<d> jVar4) {
        this.module = n1Var;
        this.publicDBProvider = jVar;
        this.dbManagerProvider = jVar2;
        this.dashSecureConfigProvider = jVar3;
        this.cbAuthStorageProvider = jVar4;
    }

    public static q1 a(n1 n1Var, j<w> jVar, j<m> jVar2, j<com.disney.wdpro.dash.dash_secure.e> jVar3, j<d> jVar4) {
        return new q1(n1Var, jVar, jVar2, jVar3, jVar4);
    }

    public static i<ThemeableHeaderDataDTO> c(n1 n1Var, w wVar, m mVar, com.disney.wdpro.dash.dash_secure.e eVar, d dVar) {
        return (i) tk0.i.e(n1Var.d(wVar, mVar, eVar, dVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i<ThemeableHeaderDataDTO> get() {
        return c(this.module, (w) this.publicDBProvider.get(), (m) this.dbManagerProvider.get(), (com.disney.wdpro.dash.dash_secure.e) this.dashSecureConfigProvider.get(), (d) this.cbAuthStorageProvider.get());
    }
}
