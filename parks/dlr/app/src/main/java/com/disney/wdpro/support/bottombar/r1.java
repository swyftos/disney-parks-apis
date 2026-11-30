package com.disney.wdpro.support.bottombar;

import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.dash.dao.j;
import com.disney.wdpro.facility.dto.ThemeableHeaderDataDTO;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class r1 implements e<j<ThemeableHeaderDataDTO>> {
    private final n1 module;
    private final tk0.j<w> publicDBProvider;

    private r1(n1 n1Var, tk0.j<w> jVar) {
        this.module = n1Var;
        this.publicDBProvider = jVar;
    }

    public static r1 a(n1 n1Var, tk0.j<w> jVar) {
        return new r1(n1Var, jVar);
    }

    public static j<ThemeableHeaderDataDTO> c(n1 n1Var, w wVar) {
        return (j) i.e(n1Var.e(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public j<ThemeableHeaderDataDTO> get() {
        return c(this.module, (w) this.publicDBProvider.get());
    }
}
