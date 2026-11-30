package com.disney.wdpro.support.bottombar;

import com.disney.wdpro.dash.dao.i;
import com.disney.wdpro.dash.dao.l;
import com.disney.wdpro.dash.dao.s0;
import com.disney.wdpro.facility.dto.ThemeableHeaderDataDTO;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class p1 implements e<s0> {
    private final n1 module;
    private final j<i<ThemeableHeaderDataDTO>> privateDaoProvider;
    private final j<com.disney.wdpro.dash.dao.j<ThemeableHeaderDataDTO>> publicDaoProvider;
    private final j<l<ThemeableHeaderDataDTO>> semiPrivateDaoProvider;

    private p1(n1 n1Var, j<com.disney.wdpro.dash.dao.j<ThemeableHeaderDataDTO>> jVar, j<l<ThemeableHeaderDataDTO>> jVar2, j<i<ThemeableHeaderDataDTO>> jVar3) {
        this.module = n1Var;
        this.publicDaoProvider = jVar;
        this.semiPrivateDaoProvider = jVar2;
        this.privateDaoProvider = jVar3;
    }

    public static p1 a(n1 n1Var, j<com.disney.wdpro.dash.dao.j<ThemeableHeaderDataDTO>> jVar, j<l<ThemeableHeaderDataDTO>> jVar2, j<i<ThemeableHeaderDataDTO>> jVar3) {
        return new p1(n1Var, jVar, jVar2, jVar3);
    }

    public static s0 c(n1 n1Var, com.disney.wdpro.dash.dao.j<ThemeableHeaderDataDTO> jVar, l<ThemeableHeaderDataDTO> lVar, i<ThemeableHeaderDataDTO> iVar) {
        return (s0) tk0.i.e(n1Var.c(jVar, lVar, iVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public s0 get() {
        return c(this.module, (com.disney.wdpro.dash.dao.j) this.publicDaoProvider.get(), (l) this.semiPrivateDaoProvider.get(), (i) this.privateDaoProvider.get());
    }
}
