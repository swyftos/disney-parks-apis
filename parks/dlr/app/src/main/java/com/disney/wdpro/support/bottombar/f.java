package com.disney.wdpro.support.bottombar;

import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.dash.dao.j;
import com.disney.wdpro.park.dashboard.module.dashsecure.DashSecureConfigDto;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class f implements e<j<DashSecureConfigDto>> {
    private final e module;
    private final tk0.j<w> publicDBProvider;

    private f(e eVar, tk0.j<w> jVar) {
        this.module = eVar;
        this.publicDBProvider = jVar;
    }

    public static f a(e eVar, tk0.j<w> jVar) {
        return new f(eVar, jVar);
    }

    public static j<DashSecureConfigDto> c(e eVar, w wVar) {
        return (j) i.e(eVar.a(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public j<DashSecureConfigDto> get() {
        return c(this.module, (w) this.publicDBProvider.get());
    }
}
